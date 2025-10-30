package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
//shooter= izquierdo-0,1 / derecho-2,3/ chasis= izquierdo 4,5 / derecho 6,7

import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Subsystem;

public class Leds implements Subsystem {

    DigitalChannel led0;
    DigitalChannel led1;

    DigitalChannel led2;
    DigitalChannel led3;


    public Leds (HardwareMap hardmap) {

        led0 = hardmap.get(DigitalChannel.class,"LeftShooter1");
        led1 = hardmap.get(DigitalChannel.class,"LeftShooter2");

        led2 = hardmap.get(DigitalChannel.class,"RightShooter1");
        led3 = hardmap.get(DigitalChannel.class,"RightShooter2");



        led2.setMode(DigitalChannel.Mode.OUTPUT);
        led3.setMode(DigitalChannel.Mode.OUTPUT);

    }

    public void Azul (){

    public void Verde (){
        led2.setState(true);
        led3.setState(false);
    }

    public void Rojo (){
        led2.setState(false);
        led3.setState(true);
    }

    public void Ambar (){
        led2.setState(true);
        led3.setState(false);
    }

    public void OFF (){
        led2.setState(false);
        led3.setState(false);
    }


}

