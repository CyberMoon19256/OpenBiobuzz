package org.firstinspires.ftc.teamcode.Auto;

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

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class AutoLeaveBlue extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer;
    LLResult llResult;
    RobotHardware robotHardware = RobotHardware.getInstance();
    public int pathState;
    public int limelightID=0;
    private Pose startPose = new Pose().withHeading(0);
    private Pose leavePose = new Pose().withHeading(0);
    private Pose parkControlPose = new Pose().withHeading(0);
    private Pose parkPose = new Pose().withHeading(0);
    private PathChain move, park;


    public void buildPaths(){
        move = follower.pathBuilder()
                .addPath(new BezierLine(startPose, leavePose))
                .setTangentHeadingInterpolation()
                .build();
        park = follower.pathBuilder()
                .addPath(new BezierCurve(leavePose, parkControlPose, parkPose))
                .setTangentHeadingInterpolation()
                .build();
    }

    public void statePathUpdate(){
        switch(pathState){
            case 0:
                follower.followPath(move, true);
                setPathState(1);
                break;
            case 1:
                if(!follower.isBusy() || pathTimer.getElapsedTime()>11){
                    follower.followPath(park, true);
                    setPathState(67);
                }
                break;
            case 67:
                telemetry.addLine("Finished -- 67");
                break;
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
        double startPoseX, startPoseY,
                leavePoseX, leavePoseY,
                controlParkPoseX, controlParkPoseY,
                parkPoseX, parkPoseY;
        pathTimer = new Timer();
        opModeTimer = new Timer();
        follower = Constants.createFollower(hardwareMap);
        switch(RobotHardware.LEAVE_POINT){
            case LOADING:
                startPoseX = 125; startPoseY = 59;
                leavePoseX = 110; leavePoseY = 60;
                controlParkPoseX = 103.3; controlParkPoseY = 51;
                parkPoseX = 77; parkPoseY = 52.8;
                break;
            default: // CASE HUMAN
                startPoseX = 125; startPoseY=83;
                leavePoseX = 108.5; leavePoseY = 82.2;
                controlParkPoseX = 99.6; controlParkPoseY = 73.6;
                parkPoseX = 78; parkPoseY = 73;
        }
        startPose = startPose.withX(startPoseX).withY(startPoseY);
        leavePose = leavePose.withX(leavePoseX).withY(leavePoseY);
        parkControlPose = parkControlPose.withX(controlParkPoseX).withY(controlParkPoseY);
        parkPose = parkPose.withX(parkPoseX).withY(parkPoseY);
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

