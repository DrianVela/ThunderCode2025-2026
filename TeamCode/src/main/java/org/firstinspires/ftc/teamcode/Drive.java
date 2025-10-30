package org.firstinspires.ftc.teamcode;


import com.bylazar.gamepad.Gamepad;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.drivebase.DifferentialDrive;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

@TeleOp
public class Drive extends CommandOpMode {

   MotorEx motor1;
   MotorEx motor2;
   MotorEx motor3;
   MotorEx motor4;

   MecanumDrive motores;

   GamepadEx controlps4;

    @Override
    public void initialize() {

        motor1 = new MotorEx(hardwareMap, "MotorFL");
        motor2 = new MotorEx(hardwareMap, "MotorFR");
        motor3 = new MotorEx(hardwareMap, "MotorBl");
        motor4 = new MotorEx(hardwareMap, "MotorBR");

        motores = new MecanumDrive(motor1, motor2, motor3, motor4);;

        controlps4 = new GamepadEx(gamepad1);

        motor1.setInverted(true);
        motor2.setInverted(true);
        motor3.setInverted(true);
        motor4.setInverted(true);


        motor1.setZeroPowerBehavior(MotorEx.ZeroPowerBehavior.BRAKE);
        motor2.setZeroPowerBehavior(MotorEx.ZeroPowerBehavior.BRAKE);
        motor3.setZeroPowerBehavior(MotorEx.ZeroPowerBehavior.BRAKE);
        motor4.setZeroPowerBehavior(MotorEx.ZeroPowerBehavior.BRAKE);



    }

    public double deadband(double value){
        if(Math.abs(value) < 0.05)
            return value;
        else
            return 0;
    }




    @Override
    public void run() {
        super.run();

        double rojo = controlps4.getLeftY();
        double azul = controlps4.getLeftX();
        double verde = controlps4.getRightX();

        motores.driveRobotCentric(rojo, azul, deadband(verde));




    }
}