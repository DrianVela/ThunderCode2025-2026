package org.firstinspires.ftc.teamcode;



import static com.seattlesolvers.solverslib.gamepad.GamepadExExtKt.whenInactive;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.RunCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.drivebase.DifferentialDrive;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.hardware.ServoEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorGroup;
import com.seattlesolvers.solverslib.util.TelemetryData;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

// poner en la drive hub el dato de la velocidad que te da el motor
//transformarlo a rpm
// hacer un comando de que llegue a cierta velocidad se apague para probar
// realizar la rutina de algoritmo de disparo
//rutina para cancelar

@TeleOp
public class test extends CommandOpMode {

    GamepadEx controlps4;

    Chasis chasis;

    Leds led;


    @Override
    public void initialize() {

        controlps4 = new GamepadEx(gamepad1);

        chasis = new Chasis(hardwareMap);

        led = new Leds(hardwareMap);

    }

    public double deadband (double value){
        if (Math.abs(value)>0.1){
            return value;
        }
        else return 0;
    }



    @Override
    public void run() {
        super.run();
        chasis.move(deadband(-controlps4.getLeftY()),deadband( controlps4.getLeftX()),deadband(controlps4.getRightX()));

        controlps4.getGamepadButton(GamepadKeys.Button.A)
                .whenPressed(new InstantCommand(() -> chasis.llanta1()))
                .whenInactive(new InstantCommand(() -> chasis.stop()));

        controlps4.getGamepadButton(GamepadKeys.Button.B)
                .whenPressed(new InstantCommand(() -> chasis.llanta2()))
                .whenInactive(new InstantCommand(() -> chasis.stop()));

        controlps4.getGamepadButton(GamepadKeys.Button.X)
                .whenPressed(new InstantCommand(() -> chasis.llanta3()))
                .whenInactive(new InstantCommand(() -> chasis.stop()));

        controlps4.getGamepadButton(GamepadKeys.Button.Y)
                .whenPressed(new InstantCommand(() -> chasis.llanta4()))
                .whenInactive(new InstantCommand(() -> chasis.stop()));



        controlps4.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whenPressed(new InstantCommand(() -> led.Verde()));

        controlps4.getGamepadButton(GamepadKeys.Button.DPAD_RIGHT)
                .whenPressed(new InstantCommand(() -> led.Rojo()));

        controlps4.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(new InstantCommand(() -> led.Ambar()));


    }
}