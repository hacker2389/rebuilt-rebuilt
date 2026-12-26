package com.nicoletfear.lib.device.absencoder;

import static com.nicoletfear.lib.unit.FrequencyUnit.Hertz;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.AngularVelocity;

import com.ctre.phoenix6.StatusSignal;
import com.nicoletfear.TestUtils;
import com.nicoletfear.lib.DeviceConstants;
import com.nicoletfear.lib.device.TestDeviceBuilders;

class CanCoderTest {
    @BeforeAll
    static void initialize() {
        assert HAL.initialize();
    }

    @AfterAll
    static void shutdown() {
        HAL.shutdown();
    }

    @Test
    void constructor() throws NoSuchFieldException, IllegalAccessException {
        AbsoluteEncoder absoluteEncoder = TestDeviceBuilders.absoluteEncoderBuilder(0, 1).build();
        StatusSignal<Angle> positionSignal = TestUtils.getPrivateField(CanCoder.class, absoluteEncoder,
    "positionSignal");
        StatusSignal<AngularVelocity> velocitySignal = TestUtils.getPrivateField(CanCoder.class, absoluteEncoder,
    "velocitySignal");
        double desiredStatusSignalUpdateFrequency = DeviceConstants.STATUS_SIGNAL_UPDATE_FREQUENCY.in(Hertz);
        assertEquals(desiredStatusSignalUpdateFrequency, positionSignal.getAppliedUpdateFrequency());
        assertEquals(desiredStatusSignalUpdateFrequency, velocitySignal.getAppliedUpdateFrequency());
    }
}
