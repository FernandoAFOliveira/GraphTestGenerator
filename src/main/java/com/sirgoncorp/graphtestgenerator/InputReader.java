package com.sirgoncorp.graphtestgenerator;

import java.util.Objects;
import java.util.Scanner;

public final class InputReader {
    private final Scanner input;

    public InputReader(Scanner input) {
        this.input = Objects.requireNonNull(
                input,
                "Input scanner cannot be null."
        );
    }

    public String readFilename() {
        while (true) {
            System.out.print("Output filename: ");
            String filename = input.nextLine().trim();

            if (!filename.isEmpty()) {
                return filename;
            }

            System.out.println("The filename cannot be empty.");
        }
    }

    private void printPrompt(
            String prompt,
            int minValue,
            int maxValue) {

        if (minValue == maxValue) {
            System.out.printf("%s (%d): ", prompt, minValue);
        } else {
            System.out.printf(
                    "%s (%d-%d): ",
                    prompt,
                    minValue,
                    maxValue
            );
        }
    }

    private void printPrompt(
            String prompt,
            long minValue,
            long maxValue) {

        if (minValue == maxValue) {
            System.out.printf("%s (%d): ", prompt, minValue);
        } else {
            System.out.printf(
                    "%s (%d-%d): ",
                    prompt,
                    minValue,
                    maxValue
            );
        }
    }

    public int readIntInRange(
            String prompt,
            int minValue,
            int maxValue) {

        validateRange(minValue, maxValue);

        while (true) {
            printPrompt(prompt, minValue, maxValue);
            String line = input.nextLine().trim();

            try {
                int value = Integer.parseInt(line);

                if (value >= minValue && value <= maxValue) {
                    return value;
                }

                System.out.printf(
                        "Enter a value between %d and %d.%n",
                        minValue,
                        maxValue
                );
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    public long readLongInRange(
            String prompt,
            long minValue,
            long maxValue) {

        validateRange(minValue, maxValue);

        while (true) {
            printPrompt(prompt, minValue, maxValue);
            String line = input.nextLine().trim();

            try {
                long value = Long.parseLong(line);

                if (value >= minValue && value <= maxValue) {
                    return value;
                }

                System.out.printf(
                        "Enter a value between %d and %d.%n",
                        minValue,
                        maxValue
                );
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    public long readLong(String prompt) {
        while (true) {
            System.out.printf("%s: ", prompt);
            String line = input.nextLine().trim();

            try {
                return Long.parseLong(line);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid whole number.");
            }
        }
    }

    private void validateRange(
            long minValue,
            long maxValue) {

        if (minValue > maxValue) {
            throw new IllegalArgumentException(
                    "Minimum value cannot exceed maximum value."
            );
        }
    }
}