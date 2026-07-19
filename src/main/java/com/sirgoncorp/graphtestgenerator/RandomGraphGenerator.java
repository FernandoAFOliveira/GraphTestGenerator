package com.sirgoncorp.graphtestgenerator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class RandomGraphGenerator implements TestGenerator {
    @Override
    public GraphTest generate(InputReader input) {
        System.out.println();
        System.out.println("Random stress-test graph");
        System.out.println("------------------------");

        int cities = input.readIntInRange(
                "Number of cities: ",
                2,
                GeneratorLimits.MAX_CITIES
        );

        long possiblePairs = (long) cities * (cities - 1) / 2;
        int maximumAllowedRoads = (int) Math.min(
                possiblePairs,
                GeneratorLimits.MAX_ROADS
        );

        int roadCount = input.readIntInRange(
                "Number of roads: ",
                cities - 1,
                maximumAllowedRoads
        );

        int source = input.readIntInRange(
                "Source city: ",
                1,
                cities
        );

        long targetDistance = input.readLongInRange(
                "Target distance L: ",
                0,
                GeneratorLimits.MAX_DISTANCE
        );

        int minimumWeight = input.readIntInRange(
                "Minimum road weight: ",
                1,
                GeneratorLimits.MAX_WEIGHT
        );

        int maximumWeight = input.readIntInRange(
                "Maximum road weight: ",
                minimumWeight,
                GeneratorLimits.MAX_WEIGHT
        );

        long seed = input.readLong("Random seed: ");
        Random random = new Random(seed);
        List<Road> roads = new ArrayList<>(roadCount);
        Set<Long> existingRoads = new HashSet<>(roadCount * 2);

        for (int city = 2; city <= cities; city++) {
            int connectedCity = random.nextInt(city - 1) + 1;
            addRoad(
                    roads,
                    existingRoads,
                    connectedCity,
                    city,
                    randomWeight(random, minimumWeight, maximumWeight)
            );
        }

        while (roads.size() < roadCount) {
            int u = random.nextInt(cities) + 1;
            int v = random.nextInt(cities) + 1;

            if (u == v || existingRoads.contains(createRoadKey(u, v))) {
                continue;
            }

            addRoad(
                    roads,
                    existingRoads,
                    u,
                    v,
                    randomWeight(random, minimumWeight, maximumWeight)
            );
        }

        return new GraphTest(
                cities,
                source,
                targetDistance,
                roads,
                null,
                seed
        );
    }

    private int randomWeight(Random random, int minimum, int maximum) {
        return random.nextInt(maximum - minimum + 1) + minimum;
    }

    private void addRoad(
            List<Road> roads,
            Set<Long> existingRoads,
            int source,
            int destination,
            int weight) {

        roads.add(new Road(source, destination, weight));
        existingRoads.add(createRoadKey(source, destination));
    }

    private long createRoadKey(int u, int v) {
        int smaller = Math.min(u, v);
        int larger = Math.max(u, v);
        return ((long) smaller << 32) | (larger & 0xffffffffL);
    }
}
