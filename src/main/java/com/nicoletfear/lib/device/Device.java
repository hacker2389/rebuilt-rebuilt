package com.nicoletfear.lib.device;

/**
 * Represents any device on the robot.
 *
 * <p>This implements AutoCloseable so that we can easily deconstruct devices during tests.
 *
 * @param <I> the inputs type for this device
 */
public interface Device<I> extends AutoCloseable {

    /**
     * Updates the provided inputs with the device's current status.
     *
     * <p>This is done instead of simply returning a new inputs object so that we can reuse inputs objects, and don't
     * have to waste time each loop period allocating a bunch of new inputs objects.
     *
     * @param inputs object that should be populated with the device's current inputs
     */
    void updateInputs(I inputs);
}
