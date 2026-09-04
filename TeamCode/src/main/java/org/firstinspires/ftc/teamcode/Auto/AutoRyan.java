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
public class AutoRyan extends OpMode {

    private Follower follower;

    private Timer pathTimer;
    private Timer opModeTimer;

    private LLResult llResult;

    private final RobotHardware robotHardware = RobotHardware.getInstance();

    private int pathState = -1;
    private int limelightID = 0;

    private Pose startPose = new Pose().withHeading(0);
    private Pose leavePose = new Pose().withHeading(0);
    private Pose parkControlPose = new Pose().withHeading(0);
    private Pose parkPose = new Pose().withHeading(0);

    private PathChain move;
    private PathChain park;


    public void buildPaths() {

        // START -> LEAVE
        move = follower.pathBuilder()
                .addPath(new BezierLine(
                        startPose,
                        leavePose
                ))
                .setConstantHeadingInterpolation(startPose.getHeading())
                .build();

        // LEAVE -> PARK
        park = follower.pathBuilder()
                .addPath(new BezierCurve(
                        leavePose,
                        parkControlPose,
                        parkPose
                ))
                .setConstantHeadingInterpolation(leavePose.getHeading())
                .build();
    }


    public void statePathUpdate() {

        switch (pathState) {

            /*
             * STATE 0
             * Start first trajectory:
             *
             * startPose -> leavePose
             */
            case 0:

                follower.followPath(move, true);

                setPathState(1);

                break;


            /*
             * STATE 1
             * Wait until first trajectory is finished.
             */
            case 1:

                if (!follower.isBusy()) {

                    follower.followPath(park, true);

                    setPathState(2);
                }

                break;


            /*
             * STATE 2
             * Wait until park trajectory is finished.
             */
            case 2:

                if (!follower.isBusy()) {

                    setPathState(67);
                }

                break;


            /*
             * STATE 67
             * Autonomous finished.
             */
            case 67:

                telemetry.addLine("Autonomous finished");

                break;


            default:

                telemetry.addData(
                        "Autonomous state",
                        "Waiting / invalid state: " + pathState
                );

                break;
        }
    }


    private void setPathState(int newState) {

        pathState = newState;

        pathTimer.resetTimer();
    }


    @Override
    public void init() {

        double startPoseX;
        double startPoseY;

        double leavePoseX;
        double leavePoseY;

        double controlParkPoseX;
        double controlParkPoseY;

        double parkPoseX;
        double parkPoseY;


        /*
         * Select coordinates according to starting position.
         */
        switch (RobotHardware.LEAVE_POINT) {

            case LOADING:

                startPoseX = 125;
                startPoseY = 59;

                leavePoseX = 110;
                leavePoseY = 60;

                controlParkPoseX = 103.3;
                controlParkPoseY = 51;

                parkPoseX = 77;
                parkPoseY = 52.8;

                break;


            default: // HUMAN

                startPoseX = 125;
                startPoseY = 83;

                leavePoseX = 108.5;
                leavePoseY = 82.2;

                controlParkPoseX = 99.6;
                controlParkPoseY = 73.6;

                parkPoseX = 78;
                parkPoseY = 73;

                break;
        }


        /*
         * Build poses.
         */
        startPose = startPose
                .withX(startPoseX)
                .withY(startPoseY);

        leavePose = leavePose
                .withX(leavePoseX)
                .withY(leavePoseY);

        parkControlPose = parkControlPose
                .withX(controlParkPoseX)
                .withY(controlParkPoseY);

        parkPose = parkPose
                .withX(parkPoseX)
                .withY(parkPoseY);


        /*
         * Timers.
         */
        pathTimer = new Timer();
        opModeTimer = new Timer();


        /*
         * Pedro Pathing.
         */
        follower = Constants.createFollower(hardwareMap);


        /*
         * Robot hardware.
         */
        robotHardware.init(hardwareMap, true);


        /*
         * Command scheduler.
         */
        CommandScheduler.getInstance().reset();


        /*
         * Build paths AFTER follower and poses are initialized.
         */
        buildPaths();


        /*
         * Tell Pedro Pathing the real starting position.
         */
        follower.setStartingPose(startPose);


        /*
         * Do not run autonomous before START.
         */
        pathState = -1;


        telemetry.addLine("AutoLeaveBlue initialized");
        telemetry.addData("Start X", startPose.getX());
        telemetry.addData("Start Y", startPose.getY());
        telemetry.addData("Leave X", leavePose.getX());
        telemetry.addData("Leave Y", leavePose.getY());
        telemetry.addData("Park X", parkPose.getX());
        telemetry.addData("Park Y", parkPose.getY());

        telemetry.update();
    }


    @Override
    public void start() {

        opModeTimer.resetTimer();

        /*
         * Start autonomous state machine.
         */
        setPathState(0);

        /*
         * Start first path immediately.
         */
        statePathUpdate();
    }


    @Override
    public void loop() {

        /*
         * Update command scheduler.
         */
        CommandScheduler.getInstance().run();


        /*
         * VERY IMPORTANT:
         * Pedro Pathing must be updated every loop.
         */
        follower.update();


        /*
         * Update autonomous state machine.
         */
        statePathUpdate();


        /*
         * Limelight
         */
        if (limelightID == 0) {

            llResult = robotHardware.limelight.getLatestResult();

            if (llResult != null
                    && llResult.isValid()
                    && !llResult.getFiducialResults().isEmpty()) {

                limelightID =
                        llResult
                                .getFiducialResults()
                                .get(0)
                                .getFiducialId();
            }
        }


        /*
         * Save final/current pose for TeleOp.
         */
        RobotHardware.endPose = follower.getPose();


        /*
         * Telemetry
         */
        telemetry.addData("Path state", pathState);

        telemetry.addData(
                "Follower busy",
                follower.isBusy()
        );

        telemetry.addData(
                "Path time",
                "%.2f s",
                pathTimer.getElapsedTimeSeconds()
        );

        telemetry.addData(
                "X",
                "%.2f",
                follower.getPose().getX()
        );

        telemetry.addData(
                "Y",
                "%.2f",
                follower.getPose().getY()
        );

        telemetry.addData(
                "Heading",
                "%.2f deg",
                Math.toDegrees(follower.getPose().getHeading())
        );

        telemetry.addData(
                "Limelight ID",
                limelightID
        );

        telemetry.update();
    }
}
