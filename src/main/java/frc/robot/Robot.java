// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.security.PrivateKey;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.TimedRobot;

/**
 * The methods in this class are called automatically corresponding to each mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {


    private double x;
     private SparkMax LeftLead;
     private SparkMax RightLead;
     private SparkMax LeftFollow;
     private SparkMax RightFollow;
     @SuppressWarnings("unused")
    private SparkMaxConfig motorConfig;

     private RelativeEncoder leftencoder;

     private boolean overXft(double x) {
      double dist = leftencoder.getPosition() * 2/5 * Math.PI ;
      if (dist >= x *12)
      {return true;
      } else {
        return false;
      }
     };

  /**
   * This function is run when the robot is first started up and should be used for any
   * initialization code.
   */
  public Robot() {
  //  LeftLead = new SparkMax(5,MotorType.kBrushless);
  // LeftFollow = new SparkMax(6,MotorType.kBrushless);
  //  RightFollow = new SparkMax(7,MotorType.kBrushless);
  //  RightLead = new SparkMax(8,MotorType.kBrushless);

    // leftencoder = LeftLead.getEncoder();
    // leftencoder.setPosition(0);

    // motorConfig = new SparkMaxConfig();

    // motorConfig.smartCurrentLimit(10,20);
    // motorConfig.idleMode(IdleMode.kBrake);


    // LeftLead.configure(motorConfig,com.revrobotics.ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    // RightLead.configure(motorConfig,com.revrobotics.ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);

    // LeftFollow.configure(motorConfig.follow(LeftLead), com.revrobotics.ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    
    // RightFollow.configure(motorConfig.follow(RightLead),com.revrobotics.ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters );

  
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>This runs after the mode specific periodic functions, but before LiveWindow and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {

  }

  @Override
  public void autonomousInit() {
  //  leftencoder.setPosition(0); 
  //  RightLead.set(0.5);
  //  LeftLead.set(0.5);
  

  }


  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {
    x = Math.pow(.5,DriverStation.getMatchTime());
    // RightLead.set();
    // LeftLead.set(Math.pow(.5,DriverStation.getMatchTime()));
    //  if (overXft(7)) {
  //     RightLead.set(0);
  //     LeftLead.set(0);
  //  } 
  }

  /** This function is called once when teleop is enabled. */
  @Override
  public void teleopInit() {}

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {}

  /** This function is called once when the robot is disabled. */
  @Override
  public void disabledInit() {}

  /** This function is called periodically when disabled. */
  @Override
  public void disabledPeriodic() {
  //  RightLead.set(0);
 //   LeftLead.set(0);
  }

  /** This function is called once when test mode is enabled. */
  @Override
  public void testInit() {}

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {}

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {}

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {}
}
