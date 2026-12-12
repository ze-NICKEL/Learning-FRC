package frc.robot.subsystems;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.IntakeConstants;

public class Intake extends SubsystemBase {

    IntakeConstants intakeConstants = new IntakeConstants();

    
    TalonFX rightIntakeMotor = new TalonFX(intakeConstants.rightIntakeMotorID);
    TalonFX leftIntakeMotor = new TalonFX(intakeConstants.leftIntakeMotorID);
    TalonFX leftRetractMotor = new TalonFX(IntakeConstants.leftRetractID);
    TalonFX rightRetractMotor = new TalonFX(IntakeConstants.rightRetractID);


    Follower rightRetractFollower = new Follower(leftRetractMotor.getDeviceID(), MotorAlignmentValue.Opposed);
    Follower intakeFollower = new Follower(rightIntakeMotor.getDeviceID(), MotorAlignmentValue.Opposed);

    VelocityTorqueCurrentFOC intakeVelRequest = new VelocityTorqueCurrentFOC(0.0);


    MotionMagicVoltage retractRequest = new MotionMagicVoltage(0.0);
    public Intake() {
        rightIntakeMotor.getConfigurator().apply(IntakeConstants.getIntakeMotorConfig());
        leftRetractMotor.getConfigurator().apply(IntakeConstants.getRetractMotorConfiguration());
        
        leftIntakeMotor.getConfigurator().apply(IntakeConstants.getIntakeMotorConfig());
        leftRetractMotor.getConfigurator().apply(IntakeConstants.getRetractMotorConfiguration());

        leftIntakeMotor.setControl(intakeFollower);
        rightRetractMotor.setControl(rightRetractFollower);
    }

    @Override
    public void periodic() {
        
    }

    public Command fullIntake() { 
        return Commands.run(() -> { 
            leftRetractMotor.setControl(retractRequest.withPosition(IntakeConstants.retractDistance));
            //rightRetractMotor.setControl(retractRequest.withPosition(IntakeConstants.retractDistance));
            //leftIntakeMotor.setControl(intakeVelRequest.withVelocity(IntakeConstants.intakeVelocityRPS)); 
            rightIntakeMotor.setControl(intakeVelRequest.withVelocity(IntakeConstants.intakeVelocityRPS)); 
        }, this); 
    }  

    public Command stopIntake() {
        return Commands.run(() -> {
            leftRetractMotor.setControl(retractRequest.withPosition(0));
            //rightRetractMotor.setControl(retractRequest.withPosition(0));
            //leftIntakeMotor.setControl(intakeVelRequest.withVelocity(0));
            rightIntakeMotor.setControl(intakeVelRequest.withVelocity(0));
        }, this);
    }
}
