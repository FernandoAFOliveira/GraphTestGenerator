package com.sirgoncorp.graphtestgenerator;

public final class ExpectedResult {
    private final int cityTreasures;
    private final int roadTreasures;

    public ExpectedResult(int cityTreasures, int roadTreasures) {
        this.cityTreasures = cityTreasures;
        this.roadTreasures = roadTreasures;
    }

    public int getCityTreasures() {
        return cityTreasures;
    }

    public int getRoadTreasures() {
        return roadTreasures;
    }
}
