package com.nicoletfear.lib.device.beambreak;

import static com.nicoletfear.lib.unit.DistanceUnit.Meters;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.ctre.phoenix6.configs.CANrangeConfiguration;
import com.nicoletfear.lib.device.TestDeviceBuilders;
import com.nicoletfear.lib.unit.Distance;
import org.junit.jupiter.api.Test;

class BeamBreakBuilderTest {
    @Test
    void withDevice() {
        BeamBreakBuilder builder = TestDeviceBuilders.canRangeBeamBreakBuilder(0);
        BeamBreakDevice device = new BeamBreakDevice.DigitalInput(1);
        BeamBreakBuilder modifiedBuilder = builder.withDevice(device);
        assertEquals(device, modifiedBuilder.device());
        assertEquals(builder.proximityThreshold(), modifiedBuilder.proximityThreshold());
    }

    @Test
    void withProximityThreshold() {
        BeamBreakBuilder builder = TestDeviceBuilders.canRangeBeamBreakBuilder(0);
        Distance proximityThreshold = Meters.of(0.5);
        BeamBreakBuilder modifiedBuilder = builder.withProximityThreshold(proximityThreshold);
        assertEquals(builder.device(), modifiedBuilder.device());
        assertEquals(proximityThreshold, modifiedBuilder.proximityThreshold());
    }

    @Test
    void getCanRangeConfiguration() {
        BeamBreakBuilder builder = TestDeviceBuilders.canRangeBeamBreakBuilder(0);
        CANrangeConfiguration configuration = builder.getCanRangeConfiguration();
        assertEquals(
                configuration.ProximityParams.ProximityThreshold,
                builder.proximityThreshold().in(Meters));
    }

    @Test
    void build() {
        BeamBreakBuilder canRangeBuilder = TestDeviceBuilders.canRangeBeamBreakBuilder(0);
        BeamBreakBuilder digitalInputBuilder = TestDeviceBuilders.digitalInputBeamBreakBuilder(0);
        assertInstanceOf(SimCanRangeBeamBreak.class, canRangeBuilder.build());
        assertInstanceOf(SimDigitalInputBeamBreak.class, digitalInputBuilder.build());
    }
}
