package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.Subsystem;
import com.seattlesolvers.solverslib.geometry.Pose2d;
import com.seattlesolvers.solverslib.geometry.Rotation2d;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class LimelightHelpers implements Subsystem {

    private static final double Mid = 72;

    private Limelight3A limelight;

    public LimelightHelpers(HardwareMap hardwareMap) {
        limelight = hardwareMap.get(Limelight3A.class, "lime");
        limelight.setPollRateHz(100); //update
        limelight.start();
    }

    //agregar clase que me de posicion de angulos tx o ty y generar movimiento a travez de pid

    public Pose2d getPose() {
        LLResult result = limelight.getLatestResult();

        if (result != null && result.isValid()) {
            Pose3D botpose = result.getBotpose();

            if (botpose != null) {

                double xMeters = botpose.getPosition().x;
                double yMeters = botpose.getPosition().y;

                double headingDegrees = botpose.getOrientation().getYaw();

                // Conversión a pedropath
                double xInches = xMeters + Mid; // FIXME verificar como toma el nuevo pedorPath la pose
                double yInches = -yMeters + Mid; // FIXME


                double headingRadians = Math.toRadians(-headingDegrees);

                return new Pose2d(xInches, yInches, new Rotation2d(headingRadians));
            }
        }
        return null;
    }
}
