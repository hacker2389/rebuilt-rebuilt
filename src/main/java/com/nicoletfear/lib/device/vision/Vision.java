package com.nicoletfear.lib.device.vision;

import com.nicoletfear.lib.device.Device;
import org.littletonrobotics.junction.AutoLog;
import org.wpilib.math.geometry.Pose2d;

/** Provides an interface for communicating with a camera, like a Limelight or a PhotonVision. */
public interface Vision extends Device<Vision.VisionInputs> {

    /** Stores the information reported by a camera. */
    @AutoLog
    static class VisionInputs {

        /** Whether the camera is connected. */
        public boolean connected = false;

        /** Whether the pose sent by the camera can be trusted (or maybe whether it exists at all; ask Soukarno). */
        public boolean hasValidPose = false;

        /** The pose the camera thinks the robot is at. */
        public Pose2d estimatedPose = new Pose2d();
    }
}
