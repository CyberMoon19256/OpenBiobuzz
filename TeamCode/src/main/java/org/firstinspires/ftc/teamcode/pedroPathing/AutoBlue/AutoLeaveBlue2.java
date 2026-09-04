package org.firstinspires.ftc.teamcode.pedroPathing.AutoBlue;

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
public class AutoLeaveBlue2 extends OpMode {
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
    private final Pose startPose = new Pose(125, 83, Math.toRadians(0));
    private final Pose control1 = new Pose(103.3, 40);
    private final Pose collect1 = new Pose(104.7, 11.4, Math.toRadians(100));
    private final Pose back = new Pose(104.5, 40, Math.toRadians(100));
    private final Pose control2 = new Pose(87.3, 40, Math.toRadians(100));
    private final Pose collect2 = new Pose(89.2,12, Math.toRadians(100));
    private final Pose control3 = new Pose(79.5,65, Math.toRadians(100));
    private final Pose control4 = new Pose(110.4,87.4, Math.toRadians(100));
    private final Pose humanHive = new Pose(103.8,192, Math.toRadians(90));
    private final Pose parkControl1 = new Pose(110.5,42);
    private final Pose parkingLoading = new Pose(78, 52, Math.toRadians(180));
    private final Pose parkControl2 = new Pose(107.7,96);
    private final Pose parkingMiddle = new Pose(78, 98, Math.toRadians(180));
    private final Pose parkControl3 = new Pose(108,142);

    private final Pose parkingHuman = new Pose(78, 143, Math.toRadians(180));
    private final Pose emergencyControl1 = new Pose(103.3, 51);
    private final Pose emergencyControl2 = new Pose(99.6, 73.6);
    private final Pose emergencyPose1 = new Pose(108.5,82.2);

    PathChain move, moveBack, moveCollect2, moveToHuman, parkLoading, parkMiddle, parkHuman;


    public void buildPaths(){
        move = follower.pathBuilder()
                .addPath(new BezierLine(startPose, emergencyPose1))
                .setTangentHeadingInterpolation()
                .build();
        parkLoading = follower.pathBuilder()
                .addPath(new BezierCurve(emergencyPose1, emergencyControl2, parkingLoading))
                .setTangentHeadingInterpolation()
                .build();
        parkMiddle = follower.pathBuilder()
                .addPath(new BezierCurve(emergencyPose1, emergencyControl2, parkingMiddle))
                .setTangentHeadingInterpolation()
                .build();
        parkHuman = follower.pathBuilder()
                .addPath(new BezierCurve(emergencyPose1, emergencyControl2, parkingHuman))
                .setTangentHeadingInterpolation()
                .build();

    }

    public void statePathUpdate(){
        switch(pathState){
            case 0:
                if(!follower.isBusy()){
                    follower.followPath(move, true);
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

