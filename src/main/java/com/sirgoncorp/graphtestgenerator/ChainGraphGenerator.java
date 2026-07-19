package com.sirgoncorp.graphtestgenerator;

import java.util.ArrayList;
import java.util.List;

public final class ChainGraphGenerator implements TestGenerator {
    @Override
    public GraphTest generate(InputReader input) {
        System.out.println();
        System.out.println("Known-answer chain graph");
        System.out.println("------------------------");

        int cities = input.readIntInRange(
                "Number of cities: ",
                2,
                GeneratorLimits.MAX_CITIES
        );

        int weight = input.readIntInRange(
                "Weight of each road: ",
                1,
                GeneratorLimits.MAX_WEIGHT
        );

        long targetDistance = input.readLongInRange(
                "Target distance L: ",
                0,
                GeneratorLimits.MAX_DISTANCE
        );

        List<Road> roads = new ArrayList<>(cities - 1);
        for (int city = 1; city < cities; city++) {
            roads.add(new Road(city, city + 1, weight));
        }

        long maximumDistance = (long) (cities - 1) * weight;
        int cityTreasures = 0;
        int roadTreasures = 0;

        if (targetDistance <= maximumDistance) {
            if (targetDistance % weight == 0) {
                cityTreasures = 1;
            } else {
                roadTreasures = 1;
            }
        }

        return new GraphTest(
                cities,
                1,
                targetDistance,
                roads,
                new ExpectedResult(cityTreasures, roadTreasures),
                null
        );
    }
}
