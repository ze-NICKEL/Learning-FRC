package frc.robot.subsystems;

import com.ctre.phoenix6.controls.PositionTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.HoodConstants;

public class Hood extends SubsystemBase {

    TalonFX hoodMotor = new TalonFX(HoodConstants.hoodMotorID);
    PositionTorqueCurrentFOC hoodPositionRequest = new PositionTorqueCurrentFOC(0.0);

    HoodConstants hoodConstants = new HoodConstants();

    CommandSwerveDrivetrain drivetrain;

    public Hood(CommandSwerveDrivetrain drivetrain) {
        this.drivetrain = drivetrain;
        hoodMotor.getConfigurator().apply(HoodConstants.getHoodMotorConfig());
    }

    @Override
    public void periodic() {
        Pose2d robotPose = drivetrain.getState().Pose;

        double targetHoodPosition = HoodConstants.getTargetHoodPosition(robotPose);
        //hoodMotor.setControl(hoodPositionRequest.withPosition(targetHoodPosition));
    }
    
}
