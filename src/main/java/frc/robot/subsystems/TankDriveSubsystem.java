// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;



public class TankDriveSubsystem extends SubsystemBase {
  /** Creates a new TankDriveSubsystem. */
  SparkMax m_leftMotorLead = new SparkMax(1, SparkLowLevel.MotorType.kBrushless);
  SparkMax m_leftMotorFollow = new SparkMax(2, SparkLowLevel.MotorType.kBrushless);
  SparkMax m_rightMotorLead = new SparkMax(3, SparkLowLevel.MotorType.kBrushless);
  SparkMax m_rightMotorFollow = new SparkMax(4, SparkLowLevel.MotorType.kBrushless);
  DifferentialDrive m_drive = new DifferentialDrive(m_leftMotorLead, m_rightMotorLead);
  public TankDriveSubsystem() {
    SparkMaxConfig leftConfig = new SparkMaxConfig();
    leftConfig.follow(1);
    m_leftMotorFollow.configure(leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    SparkMaxConfig rightConfig = new SparkMaxConfig();
    rightConfig.follow(3);
    m_rightMotorFollow.configure(rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void arcadeDrive(double xSpeed, double zRotation) {
    m_drive.arcadeDrive(xSpeed, zRotation);
  }

  public double getLeftEncoder(){
    RelativeEncoder lEncoder = m_leftMotorLead.getEncoder();
    return lEncoder.getPosition();
  }

  public double getRightEncoder(){
    RelativeEncoder rEncoder = m_rightMotorLead.getEncoder();
    return rEncoder.getPosition();
  }
}
