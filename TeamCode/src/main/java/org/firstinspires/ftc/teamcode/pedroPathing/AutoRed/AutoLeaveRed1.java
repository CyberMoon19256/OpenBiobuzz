package org.firstinspires.ftc.teamcode.pedroPathing.AutoRed;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Commands.IntakeMotorCommand;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class AutoLeaveRed1 extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer;
    LLResult llResult;
    RobotHardware robotHardware = RobotHardware.getInstance();
    public int pathState;
    public int limelightID=0;
    private final double stopperOpened = 0.5;
    private final double stopperClosed = 0.55;
    private int fillHive=0;
    private int waitForHive=0;
    private final Pose startPose = new Pose(0, 60, Math.toRadians(180));
    private final Pose collect1 = new Pose(21.3, 11.4);
    private final Pose back = new Pose(21.5, 40);
    private final Pose collect2 = new Pose(36.8, 12);
    private final Pose control1 = new Pose(22.7, 40);
    private final Pose control2 = new Pose(38.7, 40);
    private final Pose control3 = new Pose(46.5, 65);
    private final Pose control4 = new Pose(15.6, 87.4);
    private final Pose parkControl1 = new Pose(15.5, 42);
    //    private final Pose parkControl2 = new Pose(12, 63.5);
    private final Pose parkControl3 = new Pose(18.3, 96);
    //    private final Pose parkControl4 = new Pose(12, 116.8);
    private final Pose parkControl5 = new Pose(18, 142);
    //    private final Pose parkControl6 = new Pose(16, 160);
    private final Pose loadingLine = new Pose(15, 29, Math.toRadians(100));
    private final Pose loadingWall = new Pose(30, 0, Math.toRadians(100));
    private final Pose humanHive = new Pose(14, 199, Math.toRadians(90));
    private final Pose parkingLoading = new Pose(47.5, 50, Math.toRadians(180));
    private final Pose parkingMiddle = new Pose(47.5, 96, Math.toRadians(180));
    private final Pose parkingHuman = new Pose(47.5, 143,Math.toRadians(180));

    private final Pose emergencyPoint1 = new Pose(20,60);
    private final Pose emergencyControl1 = new Pose(28, 50.6);
    private final Pose emergencyPoint2 = new Pose(18.5, 83.7);
    private final Pose emergencyControl2 = new Pose(22.2, 72);

    PathChain moveCollect1, moveBack, moveCollect2, moveToHuman, parkLoading, parkMiddle, parkHuman;


    public void buildPaths(){
        moveCollect1 = follower.pathBuilder()
                .addPath(new BezierLine(startPose, emergencyPoint1))
                .setTangentHeadingInterpolation()
                .build();
        parkLoading = follower.pathBuilder()
                .addPath(new BezierCurve(emergencyPoint1, emergencyControl1, parkingLoading))
                .setTangentHeadingInterpolation()
                .build();
        parkMiddle = follower.pathBuilder()
                .addPath(new BezierCurve(humanHive,parkControl3, parkingMiddle))
                .setTangentHeadingInterpolation()
                .build();
        parkHuman = follower.pathBuilder()
                .addPath(new BezierCurve(humanHive,parkControl5, parkingHuman))
                .setTangentHeadingInterpolation()
                .build();

    }

    public void statePathUpdate(){
        switch(pathState){
            case 0:
                if(!follower.isBusy()){
                    follower.followPath(moveCollect1, true);
                    CommandScheduler.getInstance().schedule(new IntakeMotorCommand(1));
                    setPathState(1);
                }
                break;
            case 1:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<11){
                    follower.followPath(parkLoading, true);
                    setPathState(67);
                }
                break;
            case 67:
                telemetry.addLine("Finished -- 67");
            default:
                telemetry.addLine("Error in path");
        }
    }

    private void setPathState(int pathState){
        this.pathState = pathState;
        pathTimer.resetTimer();
    }

    @Override
    public void init() {
        pathTimer = new Timer();
        opModeTimer = new Timer();
        follower = Constants.createFollower(hardwareMap);
        // Faci restul initializarilor
        robotHardware.init(hardwareMap, true);
        CommandScheduler.getInstance().reset();

        buildPaths(); // MUST
        follower.setPose(startPose);
    }

    @Override
    public void loop() {
        CommandScheduler.getInstance().run();
        follower.update();
        statePathUpdate();
        telemetry.addData("path state", pathState);
        telemetry.addData("x", follower.getPose().getX());
        telemetry.addData("y", follower.getPose().getY());
        telemetry.addData("heading", follower.getPose().getHeading());
        telemetry.update();
        if(limelightID==0){
            llResult = robotHardware.limelight.getLatestResult();
            if (llResult != null && llResult.isValid()){
                limelightID = llResult.getFiducialResults().get(0).getFiducialId();
            }
        }
        RobotHardware.endPose = follower.getPose();
    }

    @Override
    public void start(){
        opModeTimer.resetTimer();
        setPathState(0);
        statePathUpdate();

        // INSERT TELEMETRY
    }
}
