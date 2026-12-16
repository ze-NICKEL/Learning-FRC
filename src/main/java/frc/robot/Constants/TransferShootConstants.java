package frc.robot.constants;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import frc.robot.constants.TunerConstants.ZONE;

public class TransferShootConstants {

    public static final int transferMotorID = 16;
    
    public static final double transferSpeedRPS = 1.5;

    public static final int leftShooterMotorID = 19;
    public static final int rightShooterMotorID = 20;

    public static double getShooterSpeed(ZONE zone) {
        switch (zone) {
            case CLOSE:
                return closeZoneVelocity;
            case MEDIUM:
                return mediumZoneVelocity;
            case FAR:
                return farZoneVelocity;
            default:
                return 0.0;
        }
    }


    public static TalonFXConfiguration getTransferMotorConfig() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        Slot0Configs slot0 = config.Slot0;

        slot0.kP = 30.0;
        slot0.kI = 0.0;
        slot0.kD = 0.2;
        slot0.kS = 5.8;
        slot0.kV = 0.148275;
        slot0.kA = 0.0;
        config.CurrentLimits.SupplyCurrentLimit = 30.0;
        config.TorqueCurrent.PeakReverseTorqueCurrent = -800.0;
        config.Feedback.SensorToMechanismRatio = (40.0/18.0) * (5) * (5);
        

        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        return config;
    }

    public static TalonFXConfiguration getShooterMotorConfig() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        Slot0Configs slot0 = config.Slot0;

        slot0.kP = 10.0;
        slot0.kI = 0.0;
        slot0.kD = 0.0;
        slot0.kS = 10.0;
        slot0.kV = 0.099;
        slot0.kA = 0.1;

        config.CurrentLimits.SupplyCurrentLimit = 40.0;

        config.TorqueCurrent.PeakReverseTorqueCurrent = 0.0;

        config.Feedback.SensorToMechanismRatio = 1.0;
        
        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;
        //config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        return config;
    }

    //TODO: TUNE
    public static double closeZoneVelocity = 30;

    public static double mediumZoneVelocity = 35;

    public static double farZoneVelocity = 44;

    public static double autoShootVelocity = 37;
    
}
