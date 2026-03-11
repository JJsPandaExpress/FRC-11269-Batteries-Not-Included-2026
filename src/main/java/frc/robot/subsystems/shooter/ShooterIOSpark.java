package frc.robot.subsystems.shooter;

import static frc.robot.subsystems.drive.DriveConstants.*;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

public class ShooterIOSpark implements ShooterIO {
  private final SparkMax shooter1 = new SparkMax(ShooterCanId, MotorType.kBrushed); // ID 8
  private final SparkMax shooter2 = new SparkMax(ShooterCanId2, MotorType.kBrushed); // ID 10
  private final SparkMax feed = new SparkMax(FeedCanId, MotorType.kBrushed); // ID 7
  private final SparkMax intake = new SparkMax(intakeCanId, MotorType.kBrushed); // ID 11
  private final SparkMax turn = new SparkMax(shooterTurn, MotorType.kBrushed); // ID 6

  public ShooterIOSpark() {
    var config = new SparkMaxConfig();
    // Fixed IdleMode path for configuration [4]
    config.idleMode(IdleMode.kCoast).smartCurrentLimit(40).voltageCompensation(12.0);

    shooter1.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    shooter2.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    feed.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    intake.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    turn.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void updateInputs(ShooterIOInputs inputs) {
    inputs.shooter1Volts = shooter1.getAppliedOutput() * shooter1.getBusVoltage();
    inputs.shooter2Volts = shooter2.getAppliedOutput() * shooter2.getBusVoltage();
    inputs.feedVolts = feed.getAppliedOutput() * feed.getBusVoltage();
    inputs.intakeVolts = intake.getAppliedOutput() * intake.getBusVoltage();
    inputs.turnVolts = turn.getAppliedOutput() * turn.getBusVoltage();
  }

  @Override
  public void setShooterMotors(double speed) {
    shooter1.set(speed);
    shooter2.set(-speed); // Motors spin in opposite directions as requested
  }

  @Override
  public void setFeedPercent(double percent) {
    feed.set(percent);
  }

  @Override
  public void setIntakePercent(double percent) {
    intake.set(percent);
  }

  @Override
  public void setTurnPercent(double percent) {
    turn.set(percent);
  }

  @Override
  public void stop() {
    shooter1.stopMotor();
    shooter2.stopMotor();
    feed.stopMotor();
    intake.stopMotor();
    turn.stopMotor();
  }
}
