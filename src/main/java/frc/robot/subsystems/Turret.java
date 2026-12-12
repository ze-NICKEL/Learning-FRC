package frc.robot.subsystems;

import com.ctre.phoenix6.controls.PositionTorqueCurrentFOC;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.SwerveConstants;
import frc.robot.constants.TunerConstants;
import frc.robot.constants.TurretConstants;

public class Turret extends SubsystemBase {
    private final TalonFX turretMotor = new TalonFX(TurretConstants.turretMotorID);
    
    private final PositionTorqueCurrentFOC positionControl = new PositionTorqueCurrentFOC(0);

    private final CommandSwerveDrivetrain drivetrain;
    private Translation2d targetPose;



    

    public Turret(CommandSwerveDrivetrain drivetrain) {
        this.drivetrain = drivetrain;
                
        // Apply configurations
        turretMotor.getConfigurator().apply(TurretConstants.getTurretMotorConfig());
        
        this.targetPose = TunerConstants.getTargetPosition();
    
    }

@Override
public void periodic() {
    
    Pose2d robotPose = drivetrain.getState().Pose;
    Translation2d targetPosition = SwerveConstants.redHub;

    double targetAngleRelativeToXAxis = Math.atan2(targetPosition.getY(), targetPosition.getX());

    double turretToTarget = robotPose.getRotation().getRadians() - targetAngleRelativeToXAxis;

    turretMotor.setControl(positionControl.withPosition(turretToTarget));


    SmartDashboard.putNumber("target", turretToTarget);
    SmartDashboard.putNumber("robotPose", robotPose.getRotation().getRadians());
    SmartDashboard.putNumber("targetAngle", targetAngleRelativeToXAxis);
    SmartDashboard.putNumber("turretPosition", turretMotor.getPosition().getValueAsDouble());

}

}
