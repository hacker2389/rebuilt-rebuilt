package com.nicoletfear.lib.device.beambreak;

import static com.nicoletfear.lib.unit.FrequencyUnit.Hertz;

import com.ctre.phoenix6.BaseStatusSignal;
import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.hardware.CANrange;
import com.nicoletfear.lib.CanId;
import com.nicoletfear.lib.Configurator;
import com.nicoletfear.lib.DeviceConstants;
import com.nicoletfear.lib.DoNotMutate;

/**
 * Real hardware implementation of {@link BeamBreak} using a CTRE CANrange sensor.
 *
 * <p>This class provides an interface between the library's beam break abstraction and a physical CANrange sensor. It
 * retrieves the sensor's detection status and reports whether the sensor is connected and whether the beam is currently
 * tripped.
 *
 * <p>The detection status is updated at 100 Hz to provide frequent sensor updates while optimizing CAN bus utilization.
 */
public class CanRangeBeamBreak implements BeamBreak {

    /** Physical CANrange sensor. */
    private final CANrange beamBreak;

    /** Status signal indicating whether the CANrange has detected an object. */
    private final StatusSignal<Boolean> trippedSignal;

    /**
     * Creates a CANrange beam break sensor using the provided CAN ID.
     *
     * <p>The sensor's detection status is configured to update at 100 Hz, and CAN bus utilization is optimized.
     *
     * @param builder builder with configuration for the CANrange sensor
     * @throws IllegalArgumentException if the configuration specifies any device type other than
     *     {@link BeamBreakDevice.CanRange}.
     */
    CanRangeBeamBreak(BeamBreakBuilder builder) {
        beamBreak = switch (builder.device()) {
            case BeamBreakDevice.CanRange(CanId id) -> new CANrange(id.id(), id.bus());
            case BeamBreakDevice.DigitalInput _ ->
                throw new IllegalArgumentException(
                        "Configuration for a CANrange beam break cannot specify a digital input");
        };

        Configurator.applyCanRangeConfiguration(beamBreak, builder.getCanRangeConfiguration());

        trippedSignal = beamBreak.getIsDetected();
        trippedSignal.setUpdateFrequency(DeviceConstants.STATUS_SIGNAL_UPDATE_FREQUENCY.in(Hertz));
        beamBreak.optimizeBusUtilization();
    }

    /**
     * Updates the provided inputs with the CANrange sensor's current status.
     *
     * <p>The detection status is refreshed and the connection status and tripped state are stored in the provided
     * inputs object.
     *
     * @param inputs object to populate with the sensor's current inputs
     */
    @Override
    public void updateInputs(BeamBreakInputs inputs) {
        trippedSignal.refresh();
        inputs.connected = BaseStatusSignal.isAllGood(trippedSignal);
        inputs.tripped = trippedSignal.getValue();
    }

    @Override
    @DoNotMutate
    public void close() {
        beamBreak.close();
    }
}
