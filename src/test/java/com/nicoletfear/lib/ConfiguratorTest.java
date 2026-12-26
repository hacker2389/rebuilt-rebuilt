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
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.configs.TalonFXConfigurator;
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
    static void setup() {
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
            try (TalonFX motor = new TalonFX(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyTalonFxConfiguration(motor, goodConfig));
                TalonFXConfigurator configurator =
                        mockedConfigurator.constructed().get(0);
                verify(configurator).apply(goodConfig);
            }

            try (TalonFX motor = new TalonFX(0, new CANBus(CANPort.CAN_S2))) {
                assertTrue(Configurator.applyTalonFxConfiguration(motor, delayedConfig));
                TalonFXConfigurator configurator =
                        mockedConfigurator.constructed().get(1);
                verify(configurator, times(2)).apply(delayedConfig);
            }

            try (TalonFX motor = new TalonFX(0, new CANBus(CANPort.CAN_S2))) {
                assertFalse(Configurator.applyTalonFxConfiguration(motor, badConfig));
                TalonFXConfigurator configurator =
                        mockedConfigurator.constructed().get(2);
                verify(configurator, times(2)).apply(badConfig);
            }
        }
    }
}
