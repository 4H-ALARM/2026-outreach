// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
    SparkFlex m_intakeMotor;
    double m_intakeMotorSpeed;

  /** Creates a new IntakeSubsystem. */
  public IntakeSubsystem(double intakeMotorSpeed) {
    m_intakeMotor = new SparkFlex(1, SparkLowLevel.MotorType.kBrushless);
    m_intakeMotorSpeed = intakeMotorSpeed;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void beginIntake(){
    m_intakeMotor.set(m_intakeMotorSpeed);
  }

  public void beginRejecting(){
    m_intakeMotor.set(-m_intakeMotorSpeed);
  }
  public void stopIntake(){
    m_intakeMotor.set(0);
  }
  public boolean isIntakeStopped(){
    boolean isStopped = m_intakeMotor.getEncoder().getVelocity() == 0;
    return isStopped;
  }
}
