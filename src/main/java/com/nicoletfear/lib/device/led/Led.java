package com.nicoletfear.lib.device.led;

import static com.nicoletfear.lib.unit.TemperatureUnit.Kelvin;

import com.nicoletfear.lib.device.Device;
import com.nicoletfear.lib.unit.Temperature;
import com.nicoletfear.lib.unit.Voltage;
import org.littletonrobotics.junction.AutoLog;
import org.wpilib.util.Color;

/** Interface for communicating with an LED controller. */
public interface Led extends Device<Led.LedInputs> {

    /**
     * Stores the inputs and status reported by an LED controller.
     *
     * <p>This class is annotated with {@link AutoLog}, allowing AdvantageKit to automatically generate an
     * {@code LedIOInputsAutoLogged} class for logging these inputs.
     */
    @AutoLog
    static class LedInputs {

        /** Whether the LED controller is currently connected. */
        public boolean connected = false;

        /** Voltage being supplied to the LED controller. */
        public Voltage voltage = Voltage.ZERO;

        /** Temperature of the LED controller. */
        public Temperature temperature = Kelvin.of(294.0);
    }

    /**
     * Sets the color of all connected LEDs to the provided color.
     *
     * @param color color for the connected LEDs
     */
    void setColor(Color color);

    /**
     * Sets the color of a specific built-in LED, intended for displaying robot status information.
     *
     * @param index the LED to set
     * @param color color for the LED
     */
    void setStatusColor(int index, Color color);
}
