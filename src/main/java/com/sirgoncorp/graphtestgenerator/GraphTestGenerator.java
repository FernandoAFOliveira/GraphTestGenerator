package com.sirgoncorp.graphtestgenerator;

import java.io.FileNotFoundException;
import java.util.Scanner;

public final class GraphTestGenerator {
    private GraphTestGenerator() {
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            InputReader input = new InputReader(scanner);

            printMenu();
            int choice = input.readIntInRange(
                    "Select a test type: ",
                    1,
                    3
            );

            String filename = input.readFilename();
            TestGenerator generator = selectGenerator(choice);
            GraphTest test = generator.generate(input);

            new GraphTestWriter().write(test, filename);
            printSummary(test, filename);
        } catch (FileNotFoundException exception) {
            System.err.println(
                    "Could not create the output file: "
                    + exception.getMessage()
            );
        }
    }

    private static void printMenu() {
        System.out.println("PA5 Test Generator");
        System.out.println();
        System.out.println("1 - Star graph with known answer");
        System.out.println("2 - Chain graph with known answer");
        System.out.println("3 - Random connected graph");
        System.out.println();
    }

    private static TestGenerator selectGenerator(int choice) {
        switch (choice) {
            case 1:
                return new StarGraphGenerator();
            case 2:
                return new ChainGraphGenerator();
            case 3:
                return new RandomGraphGenerator();
            default:
                throw new IllegalArgumentException(
                        "Unexpected menu option: " + choice
                );
        }
    }

    private static void printSummary(GraphTest test, String filename) {
        System.out.println();
        System.out.println("Created: " + filename);
        System.out.println("Cities: " + test.getCityCount());
        System.out.println("Roads: " + test.getRoads().size());

        test.getRandomSeed().ifPresent(seed ->
                System.out.println("Random seed: " + seed)
        );

        System.out.println();
        if (test.getExpectedResult().isPresent()) {
            ExpectedResult result = test.getExpectedResult().get();
            System.out.println("Expected output:");
            System.out.println(
                    "In city: " + result.getCityTreasures()
            );
            System.out.println(
                    "On the road: " + result.getRoadTreasures()
            );
        } else {
            System.out.println("Expected treasure counts are unknown.");
            System.out.println(
                    "This file is intended for stress testing."
            );
        }
    }
}
