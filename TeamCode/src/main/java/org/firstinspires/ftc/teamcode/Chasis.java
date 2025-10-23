package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Subsystem;
import com.seattlesolvers.solverslib.drivebase.DifferentialDrive;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Chasis implements Subsystem {

    MotorEx motor1;
    MotorEx motor2;

    DifferentialDrive motores;



    public Chasis(HardwareMap hardmap){


        motor1= new MotorEx(hardmap, "motor1L");
        motor2= new MotorEx(hardmap, "motor1R");

        motores= new DifferentialDrive(motor1, motor2);
    }

    public void move (double recto, double lado){
        motores.arcadeDrive(recto, lado);

    }



}
