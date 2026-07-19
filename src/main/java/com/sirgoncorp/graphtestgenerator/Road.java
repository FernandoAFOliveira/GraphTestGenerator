package com.sirgoncorp.graphtestgenerator;

public final class Road {
    private final int source;
    private final int destination;
    private final int weight;

    public Road(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public int getSource() {
        return source;
    }

    public int getDestination() {
        return destination;
    }

    public int getWeight() {
        return weight;
    }
}
