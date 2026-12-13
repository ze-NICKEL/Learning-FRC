package frc.robot.subsystems;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.networktables.DoublePublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.GenericHID.RumbleType;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.WaitUntilCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.constants.TransferShootConstants;
import frc.robot.constants.TunerConstants;
import frc.robot.constants.TunerConstants.ZONE;

public class Shooter extends SubsystemBase {

    TalonFX leftShooterMotor = new TalonFX(TransferShootConstants.leftShooterMotorID);
    TalonFX rightShooterMotor = new TalonFX(TransferShootConstants.rightShooterMotorID);

    Follower rightShooterFollower = new Follower(leftShooterMotor.getDeviceID(), MotorAlignmentValue.Opposed);
    
    NetworkTable m_table = NetworkTableInstance.getDefault().getTable("Shooter");
    DoublePublisher m_flywheelVelPub = m_table.getDoubleTopic("Flywheel/CurrentRPS").publish();

    private final VelocityTorqueCurrentFOC flywheelRequest = new VelocityTorqueCurrentFOC(0.0);

    double desiredFlwheelRPS = 0;

    TransferShootConstants transferShootConstants = new TransferShootConstants();

    boolean inCloseZone = false;

    CommandSwerveDrivetrain drivetrain;

    TunerConstants tunerConstants = new TunerConstants();

    boolean shootAllowed = false;
    boolean shootRequested = false;

    CommandXboxController driver;

    Pose2d currentPose;

    Transfer transfer;

    public Shooter(CommandSwerveDrivetrain drivetrain, Transfer transfer, CommandXboxController driver) {
        leftShooterMotor.getConfigurator().apply(TransferShootConstants.getShooterMotorConfig());
        rightShooterMotor.getConfigurator().apply(TransferShootConstants.getShooterMotorConfig());

        rightShooterMotor.setControl(rightShooterFollower);
        this.driver = driver;

        this.drivetrain = drivetrain;
        this.transfer = transfer;
    
    }


    @Override
    public void periodic() {

        currentPose = drivetrain.getState().Pose;

        if (DriverStation.isTeleopEnabled()) {

        ZONE currentZone = tunerConstants.getZone(currentPose);

        double desiredFlywheelRPS = transferShootConstants.getShooterSpeed(currentZone);

        m_flywheelVelPub.set(leftShooterMotor.getVelocity().getValueAsDouble());

        if (shootAllowed) {
            setFlywheelVelRPS(desiredFlywheelRPS);

            if (shootRequested) {
                if (leftShooterMotor.getVelocity().getValueAsDouble() >= desiredFlywheelRPS * 0.95) {
                    transfer.transfer();
                }
                else {
                    transfer.stopTransfer();
                    if (DriverStation.isTeleopEnabled()) {
                        driver.setRumble(RumbleType.kBothRumble, 0.5);
                        new WaitUntilCommand(5);
                        driver.setRumble(RumbleType.kBothRumble, 0);
                    }
                }
            }
            else {
                transfer.stopTransfer();
            }
        }
        else {
            setFlywheelVelRPS(0);
            transfer.stopTransfer();

        }

        }
        else if (DriverStation.isAutonomousEnabled()) {
            desiredFlwheelRPS = TransferShootConstants.autoShootVelocity;
            setFlywheelVelRPS(desiredFlwheelRPS);
        }
    }

    public void setFlywheelVelRPS(double velocity) {
            leftShooterMotor.setControl(flywheelRequest.withVelocity(velocity));
            //rightShooterMotor.setControl(flywheelRequest.withVelocity(velocity));        
    }

    Command setDesiredFlywheel() {
        return Commands.runOnce(() ->
        setFlywheelVelRPS(desiredFlwheelRPS)
        , this);
    }

    public void resetShootState() {
    shootAllowed = false;
    shootRequested = false;
    }

    public Command setFlywheelInitial() {
        return Commands.runOnce(() -> {
        shootAllowed = true;
               
    }, this);
    }

    public Command autonomousShoot() {
        return Commands.runOnce(() -> {
            shootAllowed = true;
            shootRequested = true;
        }, this);
    }

    public Command changeShootAllowance() {
        return new InstantCommand(() -> {
            shootAllowed = !shootAllowed;
        });
    }

    public Command requestShoot() {
        return Commands.startEnd(
            () -> shootRequested = true,
            () -> shootRequested = false,
            this);
    }

    public Command stopAutonomousShoot() {
        return Commands.runOnce(() -> {
            shootRequested = false;
            shootAllowed = false;
        }, this);
        
    }

    public Command stopAutonomousTransfer() {
        return Commands.runOnce(() -> {
            shootRequested = false;
        }, this);
    }


    public Command stopShootRequest() {
        return Commands.run(() -> {
            shootRequested = false;
        }, this);
    }

}
