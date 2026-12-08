package frc.robot;
 
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
 
import frc.robot.subsystems.SwerveSubsystem;
 
public class RobotContainer {
 
    private final SwerveSubsystem swerve =
        new SwerveSubsystem();
 
    private final CommandXboxController xbox =
        new CommandXboxController(0);
 
    public Command getAutonomousCommand() {
        return Commands.none();
    }

    public RobotContainer() {
 
        swerve.setDefaultCommand(
            swerve.run(() -> swerve.drive(
                -xbox.getLeftY(),
                -xbox.getLeftX(),
                -xbox.getRightX(),
                xbox.a().getAsBoolean()
            ))
        );
 
        xbox.y().onTrue(
            Commands.runOnce(swerve::zeroGyro, swerve)
        );
    }
}