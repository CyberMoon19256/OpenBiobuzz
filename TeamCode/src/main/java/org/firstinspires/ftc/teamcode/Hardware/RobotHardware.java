package org.firstinspires.ftc.teamcode.Hardware;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.Pose;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.subsystems.SliderSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.SliderSubsystem;

import java.util.Random;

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
    public enum alliance{
        RED,
        BLUE,
        NULL
    }
    public enum leavePoint{
        LOADING,
        HUMAN,
        NULL
    }
    //*1 inspre loading 2 inspre human
    //*blue

    public static alliance ALLIANCE = alliance.NULL;
    public static leavePoint LEAVE_POINT = leavePoint.NULL;

    public Pose blueStartingPose1 = new Pose(125,59);
    public Pose blueStartingPose2 = new Pose(125,83);
    public Pose blueParkLoadingPose1 = new Pose(78,52);
    public Pose blueParkLoadingPose2 = new Pose(78,73);
    public Pose blueParkMiddlePose1 = new Pose(78,98);
    public Pose blueParkMiddlePose2 = new Pose(78,120);
    public Pose blueParkHumanPose1 = new Pose(78,143);
    public Pose blueParkHumanPose2 = new Pose(78,166);
    public Pose blueLoadingLinePose = new Pose(109,29);
    public Pose blueLoadingWallPose = new Pose(86,0);
    public Pose blueHumanHivePose = new Pose(103,200);
    public Pose blueHumanResetPose = new Pose(125,216);

    //*red
    public Pose redStartingPose1 = new Pose(30,60);
    public Pose redStartingPose2 = new Pose(0,85);
    public Pose redParkLoadingPose1 = new Pose(47,50);
    public Pose redParkLoadingPose2 = new Pose(47,73);
    public Pose redParkMiddlePose1 = new Pose(47,96);
    public Pose redParkMiddlePose2 = new Pose(47,119);
    public Pose redParkHumanPose1 = new Pose(47,143);
    public Pose redParkHumanPose2 = new Pose(47,166);
    public Pose redLoadingLinePose = new Pose(15,29);
    public Pose redLoadingWallPose = new Pose(30,0);
    public Pose redHumanHivePose = new Pose(14,199);
    public Pose redHumanResetPose = new Pose(0,217);
    public static Pose endPose;

    public Pose2D poseZero = new Pose2D(DistanceUnit.INCH, 0,0, AngleUnit.RADIANS,0);


    public DcMotorEx frontLeft;
    public DcMotorEx backLeft;
    public DcMotorEx frontRight;
    public DcMotorEx backRight;
    public DcMotorEx intakeMotor;
    public DcMotorEx sliderMotor;
    public Servo leftClawServo;
    public Servo rightClawServo;
    public Servo stopperServo;
    public Limelight3A limelight;
    public final Random random = new Random();

    public static int sliderMax = 3300;
    public static int sliderMin = 0;
    public static int sliderMed = 1200;

    public static double P = 0.0075;
    public static double I = 0;
    public static double D = 0;
    public static double F = 0;
    public static int sliderTick = 15;
    public SliderSubsystem slider;
    public double stopperServoOpen = 0.5;
    public double stopperServoClosed = 0.55;
    public static double clawOpen = 0.16;
    public static double clawClosed = 0.045;
    public boolean clawState = true;


    public double headingClip = 0.1;


    //? tag id, 1/2(closer to loading/human)
    public Pose getParkPose(int id, int distance, alliance color){
        switch(id){
            case 21:
                switch (distance){
                    case 1:
                        switch(color){
                            case RED:
                                return redParkLoadingPose1;
                            case BLUE:
                                return blueParkHumanPose1;
                        }
                    case 2:
                        switch (color){
                            case RED:
                                return redParkLoadingPose2;
                            case BLUE:
                                return blueParkHumanPose2;
                        }
                }
            case 22:
                switch (distance){
                    case 1:
                        switch(color){
                            case RED:
                                return redParkMiddlePose1;
                            case BLUE:
                                return blueParkMiddlePose1;
                        }
                    case 2:
                        switch (color){
                            case RED:
                                return redParkMiddlePose2;
                            case BLUE:
                                return blueParkMiddlePose2;
                        }
                }
            case 23:
                switch (distance){
                    case 1:
                        switch(color){
                            case RED:
                                return redParkHumanPose1;
                            case BLUE:
                                return blueParkLoadingPose1;
                        }
                    case 2:
                        switch (color){
                            case RED:
                                return redParkHumanPose2;
                            case BLUE:
                                return blueParkLoadingPose2;
                        }
                }
        }

        return null;
    }

    public void init(HardwareMap hardwareMap, boolean isAuto) {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pp");
        pinpoint.setOffsets(0,-2, DistanceUnit.MM);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        pinpoint.setPosition(poseZero);
        frontLeft = hardwareMap.get(DcMotorEx.class, "fl");
        frontLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        frontLeft.setDirection(DcMotorEx.Direction.REVERSE);

        backLeft = hardwareMap.get(DcMotorEx.class, "bl");
        backLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        backLeft.setDirection(DcMotorEx.Direction.REVERSE);

        frontRight = hardwareMap.get(DcMotorEx.class, "fr");
        frontRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setDirection(DcMotorEx.Direction.REVERSE);

        backRight = hardwareMap.get(DcMotorEx.class, "br");
        backRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setDirection(DcMotorEx.Direction.REVERSE);

        intakeMotor = hardwareMap.get(DcMotorEx.class,"intake");
        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        sliderMotor = hardwareMap.get(DcMotorEx.class, "slider");
        sliderMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sliderMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        slider = new SliderSubsystem(P,I,D,F);

        rightClawServo = hardwareMap.get(Servo.class, "rightClaw");
        leftClawServo = hardwareMap.get(Servo.class,"leftClaw");
        rightClawServo.setPosition(clawOpen);
        leftClawServo.setPosition(clawOpen);


        stopperServo = hardwareMap.get(Servo.class, "stopper");
        stopperServo.setPosition(stopperServoClosed);

        limelight = hardwareMap.get(Limelight3A.class, "Limelight");
        limelight.pipelineSwitch(1);
        limelight.setPollRateHz(50);
        limelight.start();

        //follower = Constants.createFollower(hardwareMap);
        if (isAuto) {

        }
    }
}
