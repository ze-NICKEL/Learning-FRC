package frc.robot.subsystems;

import com.ctre.phoenix6.controls.PositionTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.TunerConstants;
import frc.robot.constants.TurretConstants;

public class Turret extends SubsystemBase {
    private final TalonFX turretMotor = new TalonFX(TurretConstants.turretMotorID);
    
    private final PositionTorqueCurrentFOC positionControl = new PositionTorqueCurrentFOC(0);

    private final CommandSwerveDrivetrain drivetrain;
    private Translation2d targetPose;

    public Turret(CommandSwerveDrivetrain drivetrain) {
        this.drivetrain = drivetrain;

        turretMotor.setPosition(0.0);

                
        // Apply configurations
        turretMotor.getConfigurator().apply(TurretConstants.getTurretMotorConfig());
        
        this.targetPose = TunerConstants.getTargetPosition();
    
    }

@Override
public void periodic() {

    Pose2d robotPose = drivetrain.getState().Pose;
    Translation2d targetPosition = TunerConstants.getTargetPosition();

    Rotation2d targetAngle =
        TunerConstants.getTargetAngleRelativeToRobot(
            robotPose,
            targetPosition
        );

    double turretRotations = targetAngle.getRotations();
    double currentRotations =
        turretMotor.getPosition().getValueAsDouble();

    double minPosition = TurretConstants.turretMinLimit / 360.0;
    double maxPosition = TurretConstants.turretMaxLimit / 360.0;

    double finalTurretAngle = currentRotations;
    double shortestDistance = Double.POSITIVE_INFINITY;

    for (int i = -1; i <= 1; i++) {

        double candidate = turretRotations + i;

        if (candidate >= minPosition && candidate <= maxPosition) {

            double distance = Math.abs(candidate - currentRotations);

            if (distance < shortestDistance) {
                shortestDistance = distance;
                finalTurretAngle = candidate;
            }
        }
    }

    turretMotor.setControl(
        positionControl.withPosition(finalTurretAngle)
    );

    SmartDashboard.putNumber("Robot X", robotPose.getX());
    SmartDashboard.putNumber("Robot Y", robotPose.getY());

    SmartDashboard.putNumber("Robot Heading",
        robotPose.getRotation().getDegrees());

    SmartDashboard.putNumber("CURRENT DEGREES",
        currentRotations * 360.0);

    SmartDashboard.putNumber("FINAL TARGET DEGREES",
        finalTurretAngle * 360.0);

    SmartDashboard.putNumber("turn degrees",
        (finalTurretAngle - currentRotations) * 360.0);

    SmartDashboard.putBoolean("Odometry Valid",
        drivetrain.isOdometryValid());


    SmartDashboard.putNumber("HubX", TunerConstants.getTargetPosition().getX());
    SmartDashboard.putNumber("HubX", TunerConstants.getTargetPosition().getY());

    SmartDashboard.putBoolean("IsRed", TunerConstants.getAlliance() == Alliance.Red);

}

}
