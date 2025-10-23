package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Subsystem;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Shooter implements Subsystem {

    MotorEx motor1;
    MotorEx motor2;


    public Shooter (HardwareMap hwMap) {

        motor1 = new MotorEx(hwMap, "Shooter");
        motor2 = new MotorEx(hwMap, "Conveyer");
    }

    public void run (double bola){
        motor1.set(bola);

    }

    public void stop (){
        motor1.set(0);
    }

    public double velocidad (){
        return( motor1.getVelocity() *60)/28;
    }

    public void run2 (double pasar){
        motor2.set(pasar);
    }

    public void stop2 (){
        motor2.set(0);
    }

    public void off (){
        if (velocidad() > 5400){
            run2(1);
        }
        else{
            run(1);
            stop2();
        }
    }

    public void alto (){
        stop();
        stop2();
    }

}

