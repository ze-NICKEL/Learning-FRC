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
    double finalTurretAngle;


    Pose2d robotPose = drivetrain.getState().Pose;
    Translation2d targetPosition = SwerveConstants.redHub;

    Rotation2d targetAngle = TunerConstants.getTargetAngleRelativeToRobot(
        robotPose,
        targetPosition
    );

    double turretRotations = targetAngle.getRotations();

    turretRotations = MathUtil.clamp(
    turretRotations,
    TurretConstants.turretMinLimit / 360.0,
    TurretConstants.turretMaxLimit / 360.0
    );

    double secondaryTurretRotation = (360.0 - turretRotations);

    if (turretRotations <= secondaryTurretRotation) {
        finalTurretAngle = turretRotations;
    } else {
        finalTurretAngle = secondaryTurretRotation;
    }

    turretMotor.setControl(
        positionControl.withPosition(turretRotations)
    );

    SmartDashboard.putNumber("Robot X", robotPose.getX());
    SmartDashboard.putNumber("Robot Y", robotPose.getY());
    SmartDashboard.putNumber("Robot Heading", robotPose.getRotation().getDegrees());

    SmartDashboard.putNumber("TARGET DEGREE", targetAngle.getDegrees());
    SmartDashboard.putNumber("CURRENT DEGREES", 
        turretMotor.getPosition().getValueAsDouble() * 360.0);
    SmartDashboard.putBoolean("Odometry Valid", drivetrain.isOdometryValid());
}

}
