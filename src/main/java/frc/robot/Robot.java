// Copyright (c) FIRST and other WPILib contributors.

// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.util.sendable.SendableRegistry;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.PowerDistribution;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.simulation.BatterySim;
import edu.wpi.first.wpilibj.simulation.JoystickSim;
import edu.wpi.first.wpilibj.simulation.PDPSim;
import edu.wpi.first.wpilibj.simulation.RoboRioSim;


/**
 * This is a demo program showing the use of the DifferentialDrive class, specifically it contains
 * the code necessary to operate a robot with tank drive.
 */
public class Robot extends TimedRobot
{
    private final DifferentialDrive robotDrive;
    private final Joystick leftStick;
    private final Joystick rightStick;

    private final PWMSparkMax leftMotor = new PWMSparkMax(0);
    private final PWMSparkMax rightMotor = new PWMSparkMax(1);


    /** Called once at the beginning of the robot program. */
    public Robot()
    {
        // We need to invert one side of the drivetrain so that positive voltages
        // result in both sides moving forward. Depending on how your robot's
        // gearbox is constructed, you might have to invert the left side instead.
        rightMotor.setInverted(true);

        robotDrive = new DifferentialDrive(leftMotor::set, rightMotor::set);
        leftStick = new Joystick(0);
        rightStick = new Joystick(1);

        SendableRegistry.addChild(robotDrive, leftMotor);
        SendableRegistry.addChild(robotDrive, rightMotor);


    }

    PowerDistribution pdp2;
    PDPSim pdp;

    @Override
    public void simulationInit() {
        pdp2 = new PowerDistribution();
        pdp = new PDPSim(pdp2);
    }

    @Override
    public void simulationPeriodic() {
        pdp.setCurrent(0, 10);
        pdp.setVoltage(pdp2.getVoltage());
        RoboRioSim.setVInVoltage(pdp.getVoltage());
    }

    @Override
    public void teleopPeriodic()
    {
        robotDrive.tankDrive(-leftStick.getY(), -rightStick.getY());
    }
}
