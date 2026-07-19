package com.sirgoncorp.graphtestgenerator;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public final class GraphTestWriter {
    public void write(GraphTest test, String filename)
            throws FileNotFoundException {

        try (PrintWriter output = new PrintWriter(filename)) {
            output.println(
                    test.getCityCount()
                    + " "
                    + test.getRoads().size()
                    + " "
                    + test.getSource()
            );

            for (Road road : test.getRoads()) {
                output.println(
                        road.getSource()
                        + " "
                        + road.getDestination()
                        + " "
                        + road.getWeight()
                );
            }

            output.println(test.getTargetDistance());
        }
    }
}
