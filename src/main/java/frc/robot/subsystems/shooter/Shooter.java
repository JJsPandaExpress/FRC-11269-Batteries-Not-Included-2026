package frc.robot.subsystems.shooter;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
  private final ShooterIO io;
  private final ShooterIOInputsAutoLogged inputs = new ShooterIOInputsAutoLogged();

  public Shooter(ShooterIO io) {
    this.io = io;
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
  }

  /** Unified control for RT: Spins Shooter, Feed, and Intake forward. */
  public void runCombined(double speed) {
    io.setShooterMotors(speed);
    io.setFeedPercent(speed);
    io.setIntakePercent(speed);
  }

  public void runTurn(double speed) {
    io.setTurnPercent(speed);
  }

  public void stop() {
    io.stop();
  }

  // Placeholder nested class to satisfy compilation when the real ShooterIOInputsAutoLogged
  // implementation is not present in the project; extend with real fields as needed.
  public static class ShooterIOInputsAutoLogged extends ShooterIO.ShooterIOInputs {
    // Example fields (add actual fields used by ShooterIO.updateInputs if known)
    // public double shooterVelocity;
    // public boolean feedRunning;
  }
}
