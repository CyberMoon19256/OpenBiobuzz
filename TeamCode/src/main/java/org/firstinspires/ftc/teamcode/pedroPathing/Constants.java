package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(15)
            .forwardZeroPowerAcceleration(-57)
            .lateralZeroPowerAcceleration(-85)
//            .translationalPIDFCoefficients(new PIDFCoefficients(0.25,0,0.03,0))
//            .headingPIDFCoefficients(new PIDFCoefficients(0.9,0,0.04,0))
//            .drivePIDFCoefficients(new FilteredPIDFCoefficients(0.25,0,0.0027,0,0))
            .translationalPIDFCoefficients(new PIDFCoefficients(0.1, 0, 0.01 ,0.03))
            .headingPIDFCoefficients(new PIDFCoefficients(2.5,0,0.1,0.005))
            .drivePIDFCoefficients(new FilteredPIDFCoefficients(0.013,0,0.0027,0,0))
            .centripetalScaling(0.00005);//0.00005 dc nu folosim pred braking
    //.predictiveBrakingCoefficients(new PredictiveBrakingCoefficients(0.3, 0.0796,0.0059));// 0.086 0.007


    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(1)
            .xVelocity(90)
            .yVelocity(69)
            .leftFrontMotorName("fl")
            .leftFrontMotorDirection(DcMotorEx.Direction.FORWARD)
            .leftRearMotorName("bl")
            .leftRearMotorDirection(DcMotorEx.Direction.FORWARD)
            .rightFrontMotorName("fr")
            .rightFrontMotorDirection(DcMotorEx.Direction.REVERSE)
            .rightRearMotorName("br")
            .rightRearMotorDirection(DcMotorEx.Direction.REVERSE);

    public static PathConstraints pathConstraints = new PathConstraints(0.99, 100, 1, 1);
    public static PinpointConstants localizerConstants = new PinpointConstants()
            .forwardPodY(-2)
            .strafePodX(0)
            .distanceUnit(DistanceUnit.INCH)
            .hardwareMapName("pp")
            .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
            .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD);

    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .pinpointLocalizer(localizerConstants)
                .build();
    }
}
