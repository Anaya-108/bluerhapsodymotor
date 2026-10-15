// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {
  private SparkMax intakeRollerMotor;
  private SparkMax intakePivotMotor;

  private SparkMaxConfig intakeRollerConfig = new SparkMaxConfig();
  private SparkMaxConfig intakePivotConfig = new SparkMaxConfig();

  private AbsoluteEncoder absEncoder;
  private SparkClosedLoopController intakePivotPID;
  /** Creates a new Intake. */
  public Intake() {
    intakeRollerMotor = new SparkMax(10, MotorType.kBrushless);
    intakePivotMotor = new SparkMax(9, MotorType.kBrushless);

    absEncoder = intakePivotMotor.getAbsoluteEncoder();
    intakePivotPID = intakePivotMotor.getClosedLoopController();

    intakeRollerConfig.idleMode(IdleMode.kCoast);
    intakeRollerConfig.smartCurrentLimit(40);

    intakePivotConfig.idleMode(IdleMode.kBrake);
    intakePivotConfig.smartCurrentLimit(40);

    intakePivotConfig.closedLoop.pid(0, 0, 0);
    intakePivotConfig.closedLoop.feedbackSensor(FeedbackSensor.kAbsoluteEncoder);
    intakePivotConfig.closedLoop.positionWrappingEnabled(true);
    intakePivotConfig.closedLoop.positionWrappingInputRange(0, 360);

  
    intakePivotConfig.absoluteEncoder.positionConversionFactor(360);

    intakePivotMotor.configure(intakePivotConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    intakeRollerMotor.configure(intakeRollerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
  }

  public void setIntakeRollerSpeed(int speed){
    intakeRollerMotor.set(speed);
  }

  public void setIntakeSetpoint(double setPivotMotorPosition){
    intakePivotPID.setSetpoint(setPivotMotorPosition, ControlType.kPosition);
  }

  

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

}
