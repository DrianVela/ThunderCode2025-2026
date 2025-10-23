package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.Encoder;
import com.pedropathing.ftc.localization.constants.DriveEncoderConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Constans;

public class Constants {

    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(10)
            .forwardZeroPowerAcceleration(-41.278)
            .lateralZeroPowerAcceleration(-59.7819)
            .useSecondaryTranslationalPIDF(false)
            .useSecondaryHeadingPIDF(false)
            .useSecondaryDrivePIDF(false)
            .centripetalScaling(0.0005)
            .translationalPIDFCoefficients(new PIDFCoefficients(0.1, 0, 0.02, 0))
            .headingPIDFCoefficients(new PIDFCoefficients(2, 0, 0.1, 0))
            .drivePIDFCoefficients(new FilteredPIDFCoefficients(0.1, 0, 0, 0.6, 0));

    public static MecanumConstants driveConstants = new MecanumConstants()
            .leftFrontMotorName(Constans.Drive.LeftMotor)
            .leftRearMotorName(Constans.Drive.lefBack)
            .rightFrontMotorName(Constans.Drive.rightMotor)
            .rightRearMotorName(Constans.Drive.rightBack)
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
            .xVelocity(57.8741)
            .yVelocity(52.295);

    public static DriveEncoderConstants localizerConstants =
            new DriveEncoderConstants()
                    .forwardTicksToInches(0.00972)
                    .strafeTicksToInches(0.01504516)
                    .turnTicksToInches(0.01344 * 1.42)
                    .robotWidth(10)
                    .robotLength(11.5)
                    .leftFrontEncoderDirection(Encoder.REVERSE)
                    .rightFrontEncoderDirection(Encoder.FORWARD)
                    .leftRearEncoderDirection(Encoder.REVERSE)
                    .rightRearEncoderDirection(Encoder.FORWARD)
                    .leftFrontMotorName(Constans.Drive.LeftMotor)
                    .rightFrontMotorName(Constans.Drive.rightMotor)
                    .leftRearMotorName(Constans.Drive.lefBack)
                    .rightRearMotorName(Constans.Drive.rightBack);

    public static PathConstraints pathConstraints = new PathConstraints(
            0.995,
            500,
            1,
            1
    );

    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .mecanumDrivetrain(driveConstants)
                .driveEncoderLocalizer(localizerConstants)
                .pathConstraints(pathConstraints)
                .build();
    }
}
