package com.nicoletfear.lib.device;

import static com.nicoletfear.lib.unit.AngleUnit.Radians;
import static com.nicoletfear.lib.unit.DistanceUnit.Meters;

import com.ctre.phoenix6.CANBus;
import com.nicoletfear.lib.CanId;
import com.nicoletfear.lib.device.absencoder.AbsoluteEncoderBuilder;
import com.nicoletfear.lib.device.beambreak.BeamBreakBuilder;
import com.nicoletfear.lib.device.beambreak.BeamBreakDevice;
import com.nicoletfear.lib.device.motor.FeedforwardValues;
import com.nicoletfear.lib.device.motor.MotorBuilder;
import com.nicoletfear.lib.simulation.SimulationManager;
import org.wpilib.hardware.bus.CANPort;

public class TestDeviceBuilders {
    public static AbsoluteEncoderBuilder absoluteEncoderBuilder(int id, int motorId) {
        return new AbsoluteEncoderBuilder(
                new CanId(new CANBus(CANPort.CAN_S2), id),
                new SimulationManager(),
                Radians.of(1.0),
                new CanId(new CANBus(CANPort.CAN_S2), motorId));
    }

    public static BeamBreakBuilder canRangeBeamBreakBuilder(int id) {
        return new BeamBreakBuilder(
                new BeamBreakDevice.CanRange(new CanId(new CANBus(CANPort.CAN_S2), id)), Meters.of(0.25));
    }

    public static BeamBreakBuilder digitalInputBeamBreakBuilder(int id) {
        return new BeamBreakBuilder(new BeamBreakDevice.DigitalInput(id), Meters.of(0.25));
    }

    public static MotorBuilder motorBuilder(int id) {
        return new MotorBuilder(
                new CanId(new CANBus(CANPort.CAN_S2), id), new SimulationManager(), new FeedforwardValues());
    }
}
