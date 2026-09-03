package org.firstinspires.ftc.teamcode.pedroPathing.AutoRed;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class AutoRed2 extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer;

    public int pathState;
    public int parkIndex = 1;
    private final Pose startPose = new Pose(0, 85, Math.toRadians(180));
    private final Pose loadingLine = new Pose(15, 29, Math.toRadians(100));
    private final Pose loadingWall = new Pose(30, 0, Math.toRadians(100));
    private final Pose humanHive = new Pose(14, 199, Math.toRadians(90));
    private final Pose parkingLoading = new Pose(47.5, 73, Math.toRadians(180));
    private final Pose parkingMiddle = new Pose(47.5, 119, Math.toRadians(180));
    private final Pose parkingHuman = new Pose(47.5, 166,Math.toRadians(180));

    PathChain moveToPollen, collect, moveToHuman, parkLoading, parkMiddle, parkHuman;


    public void buildPaths(){
        moveToPollen = follower.pathBuilder()
                .addPath(new BezierLine(startPose, loadingLine))
                .setLinearHeadingInterpolation(startPose.getHeading(), loadingLine.getHeading())
                .build();
        collect = follower.pathBuilder()
                .addPath(new BezierLine(loadingLine, loadingWall))
                .setLinearHeadingInterpolation(loadingLine.getHeading(), loadingWall.getHeading())
                .build();
        moveToHuman = follower.pathBuilder()
                .addPath(new BezierLine(loadingWall, humanHive))
                .setLinearHeadingInterpolation(loadingWall.getHeading(), humanHive.getHeading())
                .build();
        parkLoading = follower.pathBuilder()
                .addPath(new BezierLine(humanHive, parkingLoading))
                .setLinearHeadingInterpolation(humanHive.getHeading(), parkingLoading.getHeading())
                .build();
        parkMiddle = follower.pathBuilder()
                .addPath(new BezierLine(humanHive, parkingMiddle))
                .setLinearHeadingInterpolation(humanHive.getHeading(), parkingMiddle.getHeading())
                .build();
        parkHuman = follower.pathBuilder()
                .addPath(new BezierLine(humanHive, parkingHuman))
                .setLinearHeadingInterpolation(humanHive.getHeading(), parkingHuman.getHeading())
                .build();
    }

    public void statePathUpdate(){
        switch(pathState){
            case 0:
                if(!follower.isBusy()){
                    follower.followPath(moveToPollen, true);
                    setPathState(1);
                }
                break;
            case 1:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(collect, true);
                    setPathState(2);
                }
                break;
            case 2:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(moveToHuman, true);
                    setPathState(3);
                }
                break;
            case 3:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    setPathState(parkIndex+10);
                }
            case 11:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(parkLoading, true);
                    setPathState(99);
                }
                break;
            case 12:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(parkMiddle, true);
                    setPathState(99);
                }
                break;
            case 13:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(parkHuman, true);
                    setPathState(99);
                }
                break;
            case 99:
                telemetry.addLine("Finished");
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
        CommandScheduler.getInstance().reset();

        buildPaths(); // MUST
        follower.setPose(startPose);
    }

    @Override
    public void loop() {
        follower.update();
        statePathUpdate();
        telemetry.addData("path state", pathState);
        telemetry.addData("x", follower.getPose().getX());
        telemetry.addData("y", follower.getPose().getY());
        telemetry.addData("heading", follower.getPose().getHeading());
        telemetry.update();
    }

    @Override
    public void start(){
        opModeTimer.resetTimer();
        setPathState(0);
        statePathUpdate();

        // INSERT TELEMETRY
    }
}

