package com.sirgoncorp.graphtestgenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public final class GraphTest {
    private final int cityCount;
    private final int source;
    private final long targetDistance;
    private final List<Road> roads;
    private final ExpectedResult expectedResult;
    private final Long randomSeed;

    public GraphTest(
            int cityCount,
            int source,
            long targetDistance,
            List<Road> roads,
            ExpectedResult expectedResult,
            Long randomSeed) {

        this.cityCount = cityCount;
        this.source = source;
        this.targetDistance = targetDistance;
        this.roads = Collections.unmodifiableList(
                new ArrayList<>(roads)
        );
        this.expectedResult = expectedResult;
        this.randomSeed = randomSeed;
    }

    public int getCityCount() {
        return cityCount;
    }

    public int getSource() {
        return source;
    }

    public long getTargetDistance() {
        return targetDistance;
    }

    public List<Road> getRoads() {
        return roads;
    }

    public Optional<ExpectedResult> getExpectedResult() {
        return Optional.ofNullable(expectedResult);
    }

    public Optional<Long> getRandomSeed() {
        return Optional.ofNullable(randomSeed);
    }
}
