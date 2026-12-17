package frc.robot.constants;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class TurretConstants {

    public static int turretMotorID = 17;

    public static double turretMaxLimit =  200.0;
    public static double turretMinLimit = -200.0;

    public static double GEAR_RATIO = 43.5;
    
    
        public static TalonFXConfiguration getTurretMotorConfig() {
            TalonFXConfiguration config = new TalonFXConfiguration();
    
            Slot0Configs slot0 = config.Slot0;
    
            slot0.kP = 150.0;
            slot0.kI = 0.0;
            slot0.kD = 18.0;
            slot0.kV = 0.5260000228881836;
            slot0.kA = 0;
            slot0.kS = 1.7001953125;
    
            config.CurrentLimits.SupplyCurrentLimit = 35.0;
    
            config.TorqueCurrent.PeakForwardTorqueCurrent = 35.0;
            config.TorqueCurrent.PeakReverseTorqueCurrent = -35.0;
    
            config.Feedback.SensorToMechanismRatio = 43.5;
            
            config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
            config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
    
            config.ClosedLoopGeneral.ContinuousWrap = false;

            config.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
            config.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;

            config.SoftwareLimitSwitch.ForwardSoftLimitThreshold = turretMaxLimit / 360.0;  // +90

            config.SoftwareLimitSwitch.ReverseSoftLimitThreshold = turretMinLimit / 360.0;  // - 90

        return config;



    }
    
}
