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
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Commands.IntakeMotorCommand;
import org.firstinspires.ftc.teamcode.Commands.SliderMotorCommand;
import org.firstinspires.ftc.teamcode.Commands.StopperServoCommand;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class AutoBlue1 extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer, stopperTimer;
    LLResult llResult;
    RobotHardware robotHardware = RobotHardware.getInstance();

    public int pathState;
    public int limelightID=0;
    private final double stopperOpened = 0.5;
    private final double stopperClosed = 0.55;
    private int fillHive=0;
    private int waitForHive=0;
    private final Pose startPose = new Pose(125, 60, Math.toRadians(0));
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

    PathChain moveCollect1, moveBack, moveCollect2, moveToHuman, parkLoading, parkMiddle, parkHuman;


    public void buildPaths(){
        moveCollect1 = follower.pathBuilder()
                .addPath(new BezierCurve(startPose, control1, collect1))
                .setTangentHeadingInterpolation()
                .build();
        moveBack = follower.pathBuilder()
                .addPath(new BezierLine(collect1, back))
                .setTangentHeadingInterpolation()
                .setReversed()
                .build();
        moveCollect2 = follower.pathBuilder()
                .addPath(new BezierCurve(back, control2, collect2))
                .setTangentHeadingInterpolation()
                .build();
        moveToHuman = follower.pathBuilder()
                .addPath(new BezierCurve(collect2, control3, control4, humanHive))
                .setTangentHeadingInterpolation()
                .setReversed()
                .build();
        parkLoading = follower.pathBuilder()
                .addPath(new BezierCurve(humanHive, parkControl1, parkingLoading))
                .setTangentHeadingInterpolation()
                .build();
        parkMiddle = follower.pathBuilder()
                .addPath(new BezierCurve(humanHive, parkControl2, parkingMiddle))
                .setTangentHeadingInterpolation()
                .build();
        parkHuman = follower.pathBuilder()
                .addPath(new BezierCurve(humanHive, parkControl2, parkingHuman))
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
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(moveBack, true);
                    CommandScheduler.getInstance().schedule(new IntakeMotorCommand(0));
                    setPathState(2);
                }
                break;
            case 2:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(moveCollect2, true);
                    CommandScheduler.getInstance().schedule(new IntakeMotorCommand(1));
                    setPathState(3);
                }
                break;
            case 3:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<5){
                    follower.followPath(moveToHuman, true);
                    CommandScheduler.getInstance().schedule(new IntakeMotorCommand(0));
                    setPathState(4);
                }
                break;
            case 4:
                if(!follower.isBusy() || pathTimer.getElapsedTime()<7){
                    if(waitForHive<2){

                        if(fillHive<4){
                            CommandScheduler.getInstance().schedule(new SliderMotorCommand(RobotHardware.sliderMed));
                            CommandScheduler.getInstance().schedule(new StopperServoCommand(stopperOpened));
                            CommandScheduler.getInstance().schedule(new WaitCommand(100));
                            CommandScheduler.getInstance().schedule(new StopperServoCommand(stopperClosed));
                            CommandScheduler.getInstance().schedule(new WaitCommand(500));
                            fillHive++;
                        }else{
                            CommandScheduler.getInstance().schedule(new SliderMotorCommand(RobotHardware.sliderMin));
                            fillHive=0;
                            waitForHive++;
                            CommandScheduler.getInstance().schedule(new WaitCommand(2000));
                        }
                    }else{
                        setPathState(5);
                    }
                }
                break;
            case 5:

                switch(limelightID){
                    case 23:
                        if(!follower.isBusy() || pathTimer.getElapsedTime()<11){
                            follower.followPath(parkLoading, true);
                            setPathState(67);
                        }
                        break;
                    case 21:
                        if(!follower.isBusy() || pathTimer.getElapsedTime()<11){
                            follower.followPath(parkHuman, true);
                            setPathState(67);
                        }
                        break;
                    case 22:
                        if(!follower.isBusy() || pathTimer.getElapsedTime()<11){
                            follower.followPath(parkMiddle, true);
                            setPathState(67);
                        }
                        break;
                    default:
                        int x = (int) (Math.random()*3 + 1);
                        this.limelightID = x+20;
                }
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

