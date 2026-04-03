package org.firstinspires.ftc.teamcode.Hardware;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

@Config
public class RobotHardware{
    public GoBildaPinpointDriver pinpoint;
    public Follower follower;
    private static RobotHardware instance = null;
    public static RobotHardware getInstance(){
        if(instance == null){
            instance = new RobotHardware();
        }
        return instance;
    }
    public DcMotorEx frontLeft;
    public DcMotorEx backLeft;
    public DcMotorEx frontRight;
    public DcMotorEx backRight;
    public Servo servo;
    public static double servoOpen = 0;
    public static double servoClosed = 1;
    public Pose2D poseZero = new Pose2D(DistanceUnit.INCH, 0,0, AngleUnit.RADIANS,0);

    public void init(HardwareMap hardwareMap, boolean isAuto) {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pp");
        pinpoint.setOffsets(-57,-50, DistanceUnit.MM);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.REVERSED);
        pinpoint.setPosition(poseZero);
        //!PE STRAFER PROBABIL SUNT FACUTE GRESIT CABLURILE DE LA MOTOARE
        frontLeft = hardwareMap.get(DcMotorEx.class, "fl");
        frontLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        //frontLeft.setDirection(DcMotorEx.Direction.REVERSE);

        backLeft = hardwareMap.get(DcMotorEx.class, "bl");
        backLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setDirection(DcMotorEx.Direction.REVERSE);

        frontRight = hardwareMap.get(DcMotorEx.class, "fr");
        frontRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        //frontRight.setDirection(DcMotorEx.Direction.REVERSE);

        backRight = hardwareMap.get(DcMotorEx.class, "br");
        backRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setDirection(DcMotorEx.Direction.REVERSE);

        servo = hardwareMap.get(Servo.class, "servo");

        if (isAuto) {
            Constants.createFollower(hardwareMap);
        }

    }
}
