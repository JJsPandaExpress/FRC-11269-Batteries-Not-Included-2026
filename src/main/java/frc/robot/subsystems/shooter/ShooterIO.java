package frc.robot.subsystems.shooter;

import org.littletonrobotics.junction.AutoLog;

public interface ShooterIO {
  @AutoLog
  public static class ShooterIOInputs {
    public double shooter1Volts = 0.0;
    public double shooter2Volts = 0.0;
    public double feedVolts = 0.0;
    public double turnVolts = 0.0;
    public double intakeVolts = 0.0;
  }

  public default void updateInputs(ShooterIOInputs inputs) {}

  public default void setShooterMotors(double speed) {}

  public default void setFeedPercent(double percent) {}

  public default void setIntakePercent(double percent) {}

  public default void setTurnPercent(double percent) {}

  public default void stop() {}
}
