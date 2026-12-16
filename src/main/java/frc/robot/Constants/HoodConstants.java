package frc.robot.constants;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.util.Units;

public class HoodConstants {
    public static final int hoodMotorID = 18;
    public static final double hoodMinLimit = 68.0;
    public static final double hoodMaxLimit = 158.0;


    public static double getTargetHoodPosition(Pose2d robotPose) {
        Translation2d robotPoseTranslation2d = robotPose.getTranslation();
        //already abs value
        double distanceToTarget = MathUtil.clamp(Units.metersToInches(robotPoseTranslation2d.getDistance(TunerConstants.getTargetPosition())), 0.0, 250.0);
        
        //TODO: Fix hood regression, this is a placeholder
        double targetHoodPosition = -0.42 * Math.pow(distanceToTarget, 2) + (7.15 * distanceToTarget) + 15.8;
        return MathUtil.clamp(targetHoodPosition, hoodMinLimit, hoodMaxLimit) / 360.0;
    }

    public static TalonFXConfiguration getHoodMotorConfig() {
            TalonFXConfiguration config = new TalonFXConfiguration();
            Slot0Configs slot0 = config.Slot0;

            slot0.kP = 7000.0;
            slot0.kI = 0.0;
            slot0.kD = 20.0;
            slot0.kS = 5.0;
            slot0.kV = 0.0;
            slot0.kA = 2.203;
            slot0.kG = 2.0;

            config.CurrentLimits.SupplyCurrentLimit = 11.0;

            //config.TorqueCurrent.PeakReverseTorqueCurrent = 0.0;
            config.Feedback.SensorToMechanismRatio = (38.0 /12.0) * (50.0 / 2.0) * (30.0 / 30.0); //NOT ACCURATE RN
    
            /*config.MotionMagic.MotionMagicCruiseVelocity = 0.5;

            config.MotionMagic.MotionMagicAcceleration = 1.8;
            */
            
            config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
            config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

            config.SoftwareLimitSwitch.ForwardSoftLimitThreshold = hoodMaxLimit / 360.0;

            config.SoftwareLimitSwitch.ReverseSoftLimitThreshold = hoodMinLimit / 360.0;

            config.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
            config.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
            
            return config;
        }
}
