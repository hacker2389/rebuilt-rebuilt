package com.nicoletfear.lib;

import static com.nicoletfear.lib.unit.VoltageUnit.Volts;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.configs.CANcoderConfiguration;
import com.ctre.phoenix6.configs.CANcoderConfigurator;
import com.ctre.phoenix6.configs.CANrangeConfiguration;
import com.ctre.phoenix6.configs.CANrangeConfigurator;
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.MagnetSensorConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.ProximityParamsConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfigurator;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.CANrange;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.hardware.hal.HAL;

class ConfiguratorTest {
    @BeforeAll
    static void initialize() {
        assert HAL.initialize();
    }

    @AfterAll
    static void shutdown() {
        HAL.shutdown();
    }

    @Test
    void applyTalonFxConfiguration() {
        TalonFXConfiguration goodConfig = new TalonFXConfiguration();
        TalonFXConfiguration delayedConfig = new TalonFXConfiguration()
                .withMotorOutput(new MotorOutputConfigs().withNeutralMode(NeutralModeValue.Brake));
        TalonFXConfiguration badConfig = new TalonFXConfiguration()
                .withCurrentLimits(new CurrentLimitsConfigs()
                        .withStatorCurrentLimitEnable(true)
                        .withStatorCurrentLimit(Volts.raw(-1.0)));

        try (MockedConstruction<TalonFXConfigurator> mockedConfigurator =
                mockConstruction(TalonFXConfigurator.class, (mock, context) -> {
                    when(mock.apply(goodConfig)).thenReturn(StatusCode.OK);
                    when(mock.apply(delayedConfig)).thenReturn(StatusCode.ConfigFailed, StatusCode.OK);
                    when(mock.apply(badConfig)).thenReturn(StatusCode.ConfigReadWriteMismatch);
                })) {
            try (TalonFX talonFx = new TalonFX(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyTalonFxConfiguration(talonFx, goodConfig));
                TalonFXConfigurator configurator =
                        mockedConfigurator.constructed().get(0);
                verify(configurator).apply(goodConfig);
            }

            try (TalonFX talonFx = new TalonFX(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyTalonFxConfiguration(talonFx, delayedConfig));
                TalonFXConfigurator configurator =
                        mockedConfigurator.constructed().get(1);
                verify(configurator, times(2)).apply(delayedConfig);
            }

            try (TalonFX talonFx = new TalonFX(0, new CANBus(CANPort.CAN_S2))) {
                assertFalse(Configurator.applyTalonFxConfiguration(talonFx, badConfig));
                TalonFXConfigurator configurator =
                        mockedConfigurator.constructed().get(2);
                verify(configurator, times(2)).apply(badConfig);
            }
        }
    }

    @Test
    void applyCanCoderConfiguration() {
        CANcoderConfiguration goodConfig = new CANcoderConfiguration();
        CANcoderConfiguration delayedConfig = new CANcoderConfiguration()
                .withMagnetSensor(new MagnetSensorConfigs().withAbsoluteSensorDiscontinuityPoint(1.0));
        CANcoderConfiguration badConfig =
                new CANcoderConfiguration().withMagnetSensor(new MagnetSensorConfigs().withMagnetOffset(1000.0));

        try (MockedConstruction<CANcoderConfigurator> mockedConfigurator =
                mockConstruction(CANcoderConfigurator.class, (mock, context) -> {
                    when(mock.apply(goodConfig)).thenReturn(StatusCode.OK);
                    when(mock.apply(delayedConfig)).thenReturn(StatusCode.ConfigFailed, StatusCode.OK);
                    when(mock.apply(badConfig)).thenReturn(StatusCode.ConfigReadWriteMismatch);
                })) {
            try (CANcoder canCoder = new CANcoder(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyCanCoderConfiguration(canCoder, goodConfig));
                CANcoderConfigurator configurator =
                        mockedConfigurator.constructed().get(0);
                verify(configurator).apply(goodConfig);
            }

            try (CANcoder canCoder = new CANcoder(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyCanCoderConfiguration(canCoder, delayedConfig));
                CANcoderConfigurator configurator =
                        mockedConfigurator.constructed().get(1);
                verify(configurator, times(2)).apply(delayedConfig);
            }

            try (CANcoder canCoder = new CANcoder(0, new CANBus(CANPort.CAN_S2))) {
                assertFalse(Configurator.applyCanCoderConfiguration(canCoder, badConfig));
                CANcoderConfigurator configurator =
                        mockedConfigurator.constructed().get(2);
                verify(configurator, times(2)).apply(badConfig);
            }
        }
    }

    @Test
    void applyCanRangeConfiguration() {
        CANrangeConfiguration goodConfig = new CANrangeConfiguration();
        CANrangeConfiguration delayedConfig = new CANrangeConfiguration()
                .withProximityParams(new ProximityParamsConfigs().withProximityHysteresis(0.02));
        CANrangeConfiguration badConfig = new CANrangeConfiguration()
                .withProximityParams(new ProximityParamsConfigs().withProximityThreshold(999.0));

        try (MockedConstruction<CANrangeConfigurator> mockedConfigurator =
                mockConstruction(CANrangeConfigurator.class, (mock, context) -> {
                    when(mock.apply(goodConfig)).thenReturn(StatusCode.OK);
                    when(mock.apply(delayedConfig)).thenReturn(StatusCode.ConfigFailed, StatusCode.OK);
                    when(mock.apply(badConfig)).thenReturn(StatusCode.ConfigReadWriteMismatch);
                })) {
            try (CANrange canRange = new CANrange(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyCanRangeConfiguration(canRange, goodConfig));
                CANrangeConfigurator configurator =
                        mockedConfigurator.constructed().get(0);
                verify(configurator).apply(goodConfig);
            }

            try (CANrange canRange = new CANrange(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyCanRangeConfiguration(canRange, delayedConfig));
                CANrangeConfigurator configurator =
                        mockedConfigurator.constructed().get(1);
                verify(configurator, times(2)).apply(delayedConfig);
            }

            try (CANrange canRange = new CANrange(0, new CANBus(CANPort.CAN_S2))) {
                assertFalse(Configurator.applyCanRangeConfiguration(canRange, badConfig));
                CANrangeConfigurator configurator =
                        mockedConfigurator.constructed().get(2);
                verify(configurator, times(2)).apply(badConfig);
            }
        }
    }
}
