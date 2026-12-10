// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.Constants.DriverConstants;
import frc.robot.subsystems.swerveDrive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class swerveDrive extends SubsystemBase {
    private final MAXSwerveModule m_frontLeft = new MAXSwerveModule(
      DriverConstants.kFrontLeftDrivingCanId,
      DriverConstants.kFrontLeftTurningCanId,
      DriverConstants.kFrontLeftChassisAngularOffset);

    private final MAXSwerveModule m_frontRight = new MAXSwerveModule(
      DriverConstants.kFrontRightDrivingCanId,
      DriverConstants.kFrontRightTurningCanId,
      DriverConstants.kFrontRightChassisAngularOffset);
    
    private final MAXSwerveModule m_rearLeft = new MAXSwerveModule(
      DriverConstants.kRearLeftDrivingCanId,
      DriverConstants.kRearLeftTurningCanId,
      DriverConstants.kBackLeftChassisAngularOffset);

    private final MAXSwerveModule m_rearRight = new MAXSwerveModule(
      DriverConstants.kRearRightDrivingCanId,
      DriverConstants.kRearRightTurningCanId,
      DriverConstants.kBackRightChassisAngularOffset); 

  }
