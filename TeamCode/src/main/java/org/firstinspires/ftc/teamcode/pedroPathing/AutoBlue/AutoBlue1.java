package org.firstinspires.ftc.teamcode.pedroPathing.AutoBlue;

import com.pedropathing.follower.Follower;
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
public class AutoBlue1 extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer;
    LLResult llResult;
    RobotHardware robotHardware = new RobotHardware();

    public int pathState;
    public int limelightID=0;
    private final Pose startPose = new Pose(125, 60, Math.toRadians(0));
    private final Pose loadingLine = new Pose(109.5, 29, Math.toRadians(100));
    private final Pose loadingWall = new Pose(86, 0, Math.toRadians(100));
    private final Pose humanHive = new Pose(103, 200, Math.toRadians(90));
    private final Pose parkingLoading = new Pose(78, 52, Math.toRadians(180));
    private final Pose parkingMiddle = new Pose(78, 98, Math.toRadians(180));
    private final Pose parkingHuman = new Pose(78, 143, Math.toRadians(180));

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
                    CommandScheduler.getInstance().schedule(new IntakeMotorCommand(1));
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
                    setPathState(4);
                }
            case 4:
                switch(limelightID){
                    case 21:
                        if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                            follower.followPath(parkLoading, true);
                            setPathState(99);
                        }
                        break;
                    case 22:
                        if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                            follower.followPath(parkMiddle, true);
                            setPathState(99);
                        }
                        break;
                    case 23:
                        if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                            follower.followPath(parkHuman, true);
                            setPathState(99);
                        }
                        break;
                }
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
        RobotHardware.END_POSE = follower.getPose();
    }

    @Override
    public void start(){
        opModeTimer.resetTimer();
        setPathState(0);
        statePathUpdate();
        // INSERT TELEMETRY
    }
}

