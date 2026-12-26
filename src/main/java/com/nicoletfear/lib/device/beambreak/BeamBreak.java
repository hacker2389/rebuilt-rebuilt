package com.nicoletfear.lib.device.beambreak;

import com.nicoletfear.lib.device.Device;
import org.littletonrobotics.junction.AutoLog;

/**
 * Provides an interface for communicating with a beam break sensor.
 *
 * <p>{@code BeamBreakIO} abstracts the hardware-specific implementation of a beam break sensor. This allows the rest of
 * the robot code to interact with the sensor without depending on a specific hardware implementation.
 *
 * <p>Implementations of this interface are responsible for updating the sensor's connection status and whether the beam
 * is currently tripped.
 */
public interface BeamBreak extends Device<BeamBreak.BeamBreakInputs> {

    /**
     * Stores the inputs and status information reported by a beam break sensor.
     *
     * <p>This class is annotated with {@link AutoLog}, allowing AdvantageKit to automatically generate a
     * {@code BeamBreakIOInputsAutoLogged} class for logging these inputs.
     */
    @AutoLog
    static class BeamBreakInputs {

        /** Whether the beam break sensor is currently connected. */
        public boolean connected = false;

        /** Whether the beam break sensor is currently tripped. */
        public boolean tripped = false;
    }
}
