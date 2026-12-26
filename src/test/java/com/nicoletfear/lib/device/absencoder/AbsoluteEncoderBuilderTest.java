package com.nicoletfear.lib.device.absencoder;

import static com.nicoletfear.lib.unit.AngleUnit.Radians;
import static com.nicoletfear.lib.unit.AngleUnit.Rotations;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.nicoletfear.lib.CanId;
import com.nicoletfear.lib.device.TestDeviceBuilders;
import com.nicoletfear.lib.simulation.SimulationManager;
import com.nicoletfear.lib.unit.Angle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.bus.CANPort;

class AbsoluteEncoderBuilderTest {
    AbsoluteEncoderBuilder builder;

    @BeforeEach
    void setup() {
        builder = TestDeviceBuilders.absoluteEncoderBuilder(0, 1);
    }

    @Test
    void withId() {
        CanId id = new CanId(new CANBus(CANPort.CAN_S2), 2);
        AbsoluteEncoderBuilder modifiedBuilder = builder.withId(id);
        assertEquals(id, modifiedBuilder.id());
        assertEquals(builder.simulationManager(), modifiedBuilder.simulationManager());
        assertEquals(builder.offset(), modifiedBuilder.offset());
        assertEquals(builder.motorId(), modifiedBuilder.motorId());
    }

    @Test
    void withSimulationManager() {
        SimulationManager simulationManager = new SimulationManager();
        simulationManager.addMotor(TestDeviceBuilders.motorBuilder(2));
        AbsoluteEncoderBuilder modifiedBuilder = builder.withSimulationManager(simulationManager);
        assertEquals(builder.id(), modifiedBuilder.id());
        assertEquals(simulationManager, modifiedBuilder.simulationManager());
        assertEquals(builder.offset(), modifiedBuilder.offset());
        assertEquals(builder.motorId(), modifiedBuilder.motorId());
    }

    @Test
    void withOffset() {
        Angle offset = Radians.of(0.5);
        AbsoluteEncoderBuilder modifiedBuilder = builder.withOffset(offset);
        assertEquals(builder.id(), modifiedBuilder.id());
        assertEquals(builder.simulationManager(), modifiedBuilder.simulationManager());
        assertEquals(offset, modifiedBuilder.offset());
        assertEquals(builder.motorId(), modifiedBuilder.motorId());
    }

    @Test
    void withMotorId() {
        CanId motorId = new CanId(new CANBus(CANPort.CAN_S2), 2);
        AbsoluteEncoderBuilder modifiedBuilder = builder.withMotorId(motorId);
        assertEquals(builder.id(), modifiedBuilder.id());
        assertEquals(builder.simulationManager(), modifiedBuilder.simulationManager());
        assertEquals(builder.offset(), modifiedBuilder.offset());
        assertEquals(motorId, modifiedBuilder.motorId());
    }

    @Test
    void getCanCoderConfiguration() {
        CANcoderConfiguration configuration = builder.getCanCoderConfiguration();
        assertEquals(configuration.MagnetSensor.MagnetOffset, builder.offset().in(Rotations));
    }

    @Test
    void build() {
        assertInstanceOf(SimCanCoder.class, builder.build());
    }
}
