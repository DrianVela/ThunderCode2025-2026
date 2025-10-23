package org.firstinspires.ftc.teamcode;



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

    Shooter shot;

    @Override
    public void initialize() {

        controlps4 = new GamepadEx(gamepad1);

        chasis = new Chasis(hardwareMap);

        shot = new Shooter(hardwareMap);


    }





    @Override
    public void run() {
        super.run();
        chasis.move(controlps4.getLeftY(),-controlps4.getRightX());

        controlps4.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenActive(new InstantCommand(()-> shot.run(1)))
                .whenInactive(new InstantCommand(()-> shot.stop()));

        controlps4.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whenActive(new InstantCommand(()-> shot.run2(1)))
                .whenInactive(new InstantCommand(()-> shot.stop2()));

        telemetry.addData("Velocidad",shot.velocidad());
        telemetry.update();

        controlps4.getGamepadButton(GamepadKeys.Button.A)
                .whenActive(new RunCommand(()-> shot.off()))
                .whenInactive(new RunCommand(()-> shot.alto()));











    }
}