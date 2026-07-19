package com.sirgoncorp.graphtestgenerator;

import java.util.ArrayList;
import java.util.List;

public final class StarGraphGenerator implements TestGenerator {
    @Override
    public GraphTest generate(InputReader input) {
        System.out.println();
        System.out.println("Known-answer star graph");
        System.out.println("-----------------------");

        int cities = input.readIntInRange(
                "Number of cities: ",
                2,
                GeneratorLimits.MAX_CITIES
        );

        int source = input.readIntInRange(
                "Source city: ",
                1,
                cities
        );

        long targetDistance = input.readLongInRange(
                "Target distance L (2-999): ",
                2,
                GeneratorLimits.MAX_WEIGHT - 1
        );

        int availableRoads = cities - 1;
        int cityTreasures = input.readIntInRange(
                "Number of city treasures: ",
                0,
                availableRoads
        );

        int roadTreasures = input.readIntInRange(
                "Number of road treasures: ",
                0,
                availableRoads - cityTreasures
        );

        int roadTreasureWeight = (int) targetDistance + 1;
        if (roadTreasures > 0) {
            roadTreasureWeight = input.readIntInRange(
                    "Weight for roads containing treasures: ",
                    (int) targetDistance + 1,
                    GeneratorLimits.MAX_WEIGHT
            );
        }

        List<Road> roads = new ArrayList<>(availableRoads);
        int roadsCreated = 0;

        for (int city = 1; city <= cities; city++) {
            if (city == source) {
                continue;
            }

            int weight;
            if (roadsCreated < cityTreasures) {
                weight = (int) targetDistance;
            } else if (roadsCreated < cityTreasures + roadTreasures) {
                weight = roadTreasureWeight;
            } else {
                weight = (int) targetDistance - 1;
            }

            roads.add(new Road(source, city, weight));
            roadsCreated++;
        }

        return new GraphTest(
                cities,
                source,
                targetDistance,
                roads,
                new ExpectedResult(cityTreasures, roadTreasures),
                null
        );
    }
}
