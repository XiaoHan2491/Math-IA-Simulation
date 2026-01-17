// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.DataLogManager;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import frc.robot.subsystems.Elevator;
import edu.wpi.first.wpilibj.Timer;

/** This is a sample program to demonstrate the use of elevator simulation. */
public class Robot extends TimedRobot {
  private final XboxController m_joystick = new XboxController(Constants.kJoystickPort);
  private final Elevator m_elevator = new Elevator();
  private final Timer m_timer = new Timer();

  public Robot() {
  }

  @Override
  public void robotInit() {
    DataLogManager.start();
  }

  @Override
  public void robotPeriodic() {
    // Update the telemetry, including mechanism visualization, regardless of mode.
    m_elevator.updateTelemetry();
  }

  @Override
  public void simulationPeriodic() {
    // Update the simulation model.
    m_elevator.simulationPeriodic();
  }

  @Override
  public void teleopInit() {
    m_timer.reset();
    m_timer.start();
  }

  @Override
  public void teleopPeriodic() {
    double time = m_timer.get();

    if (time < 15.0) {
      // First 15 seconds: go to setpoint
      m_elevator.reachGoal(Constants.kSetpointMeters);
    } else if (time < 30.0) {
      // Next 15 seconds: return to zero
      m_elevator.reachGoal(0.0);
    } else {
      // After 30 seconds: disable behavior
      m_elevator.stop();
    }
  }

  @Override
  public void disabledInit() {
    // This just makes sure that our simulation code knows that the motor's off.
    m_elevator.stop();
  }

  @Override
  public void close() {
    m_elevator.close();
    super.close();
  }
}
