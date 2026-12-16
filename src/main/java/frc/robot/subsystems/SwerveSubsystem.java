package frc.robot.subsystems;
 
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import java.io.File;
import swervelib.SwerveDrive;
import swervelib.parser.SwerveParser;
import swervelib.telemetry.SwerveDriveTelemetry;
import swervelib.telemetry.SwerveDriveTelemetry.TelemetryVerbosity;

import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import swervelib.SwerveModule;
 


public class SwerveSubsystem extends SubsystemBase {
 
    private final SwerveDrive swerveDrive;
 
    public SwerveSubsystem() {
        SwerveDriveTelemetry.verbosity = TelemetryVerbosity.HIGH;
        
        try {
            File configDirectory = new File(
                Filesystem.getDeployDirectory(), "swerve"
            );
 
            swerveDrive = new SwerveParser(configDirectory)
                .createSwerveDrive(2.0);
 
        } catch (Exception e) {
            throw new RuntimeException(
                "Failed to initialize YAGSL swerve drive", e
            );
        }
    }
 
    public void drive(double forward, double strafe, double rotate, boolean relativity, double speed) {
        swerveDrive.drive(
            new Translation2d(forward * speed, strafe * speed),
            rotate * 2.5,
            relativity,  // Robot-relative
            false   // Closed-loop velocity control
        );
    }
 

    public void zeroGyro() {
        swerveDrive.zeroGyro();
    }
}