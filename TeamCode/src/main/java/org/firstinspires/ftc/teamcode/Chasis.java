package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Subsystem;
import com.seattlesolvers.solverslib.drivebase.DifferentialDrive;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Chasis implements Subsystem {

    MotorEx motor1;
    MotorEx motor2;
    MotorEx motor3;
    MotorEx motor4;

    MecanumDrive motores;



    public Chasis(HardwareMap hardmap){

        motor1= new MotorEx(hardmap, Constans.Drive.LeftMotor);
        motor2= new MotorEx(hardmap, Constans.Drive.rightMotor);
        motor3= new MotorEx(hardmap, Constans.Drive.lefBack);
        motor4= new MotorEx(hardmap, Constans.Drive.rightBack);

        motores= new MecanumDrive(motor1, motor2,motor3,motor4);
    }

    public void move (double x, double y, double z){
        motores.driveRobotCentric(x,y,z);


    }

    public void stop (){
        motor1.set(0);
        motor2.set(0);
        motor3.set(0);
        motor4.set(0);
    }


    public void llanta1 (){
        motor1.set(0.5);
    }

    public void llanta2 (){
        motor2.set(0.5);
    }

    public void llanta3 (){
        motor3.set(0.5);
    }

    public void llanta4 (){
        motor4.set(0.5);
    }




}
