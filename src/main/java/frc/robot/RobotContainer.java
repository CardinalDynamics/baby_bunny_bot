package frc.robot;
 
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
 
import frc.robot.subsystems.SwerveSubsystem;
 
public class RobotContainer {
 
    private boolean isToggled = false;

    private final SwerveSubsystem swerve =
        new SwerveSubsystem();
 
    private final CommandXboxController xbox =
        new CommandXboxController(0);
 
    public Command getAutonomousCommand() {
        return Commands.run(() -> swerve.drive(0.5, 0.0, 0.0, true, 1.0), swerve)
        .withTimeout(1.5)
        .andThen(() -> swerve.drive(0.0, 0.0, 0.0, true, 0.0), swerve);
    }

    public RobotContainer() {
 
        swerve.setDefaultCommand(
            swerve.run(() -> swerve.drive(
                -xbox.getLeftY(),
                -xbox.getLeftX(),
                -xbox.getRightX(),
                isToggled,
                xbox.b().getAsBoolean() ? 2: 0.5
            ))
        );
        
        xbox.a().onTrue(
            Commands.runOnce(() -> isToggled = !isToggled)
        );
        xbox.y().onTrue(
            Commands.runOnce(swerve::zeroGyro, swerve)
        );
    }
}