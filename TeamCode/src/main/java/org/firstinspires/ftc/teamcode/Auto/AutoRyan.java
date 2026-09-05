package org.firstinspires.ftc.teamcode.Auto;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;


@Autonomous(name = "Auto Leave Blue")
public class AutoRyan extends OpMode {

    private Follower follower;
    private RobotHardware robotHardware;

    private int pathState = -1;

    private boolean initializationOK = false;

    /*
     * POSES
     */
    private Pose startPose;
    private Pose leavePose;
    private Pose parkControlPose;
    private Pose parkPose;

    /*
     * PATHS
     */
    private PathChain move;
    private PathChain park;


    /*
     * ============================================================
     * BUILD PATHS
     * ============================================================
     */
    private void buildPaths() {

        /*
         * START -> LEAVE
         */
        move = follower.pathBuilder()

                .addPath(
                        new BezierLine(
                                startPose,
                                leavePose
                        )
                )

                /*
                 * All poses have heading = 0.
                 * Keep robot heading constant.
                 */
                .setConstantHeadingInterpolation(0)

                .build();


        /*
         * LEAVE -> PARK
         */
        park = follower.pathBuilder()

                .addPath(
                        new BezierCurve(
                                leavePose,
                                parkControlPose,
                                parkPose
                        )
                )

                .setConstantHeadingInterpolation(0)

                .build();
    }


    /*
     * ============================================================
     * STATE MACHINE
     * ============================================================
     */
    private void statePathUpdate() {

        /*
         * Safety:
         * never execute paths if initialization failed.
         */
        if (!initializationOK || follower == null) {
            return;
        }


        switch (pathState) {

            /*
             * ----------------------------------------------------
             * STATE 0
             *
             * Start:
             *
             * START -> LEAVE
             * ----------------------------------------------------
             */
            case 0:

                if (move != null) {

                    follower.followPath(move, true);

                    pathState = 1;

                } else {

                    telemetry.addLine(
                            "ERROR: move path is NULL"
                    );

                    pathState = -99;
                }

                break;


            /*
             * ----------------------------------------------------
             * STATE 1
             *
             * Wait for START -> LEAVE to finish.
             * ----------------------------------------------------
             */
            case 1:

                if (!follower.isBusy()) {

                    if (park != null) {

                        /*
                         * Start:
                         *
                         * LEAVE -> PARK
                         */
                        follower.followPath(park, true);

                        pathState = 2;

                    } else {

                        telemetry.addLine(
                                "ERROR: park path is NULL"
                        );

                        pathState = -99;
                    }
                }

                break;


            /*
             * ----------------------------------------------------
             * STATE 2
             *
             * Wait until PARK path is finished.
             * ----------------------------------------------------
             */
            case 2:

                if (!follower.isBusy()) {

                    pathState = 67;
                }

                break;


            /*
             * ----------------------------------------------------
             * STATE 67
             *
             * Autonomous successfully finished.
             * ----------------------------------------------------
             */
            case 67:

                telemetry.addLine(
                        "AUTONOMOUS FINISHED"
                );

                break;


            /*
             * ----------------------------------------------------
             * STATE -1
             *
             * Waiting for START.
             * ----------------------------------------------------
             */
            case -1:

                telemetry.addLine(
                        "Waiting for START..."
                );

                break;


            /*
             * ----------------------------------------------------
             * ERROR
             * ----------------------------------------------------
             */
            case -99:

                telemetry.addLine(
                        "AUTONOMOUS ERROR"
                );

                break;


            default:

                telemetry.addData(
                        "Unknown pathState",
                        pathState
                );

                break;
        }
    }


    /*
     * ============================================================
     * INIT
     * ============================================================
     */
    @Override
    public void init() {

        /*
         * --------------------------------------------------------
         * 1. Reset scheduler
         * --------------------------------------------------------
         */
        CommandScheduler.getInstance().reset();


        /*
         * --------------------------------------------------------
         * 2. GET ROBOT HARDWARE
         *
         * IMPORTANT:
         * Do this BEFORE reading RobotHardware.LEAVE_POINT.
         * --------------------------------------------------------
         */
        robotHardware = RobotHardware.getInstance();


        if (robotHardware == null) {

            telemetry.addLine(
                    "FATAL ERROR: RobotHardware is NULL"
            );

            telemetry.update();

            initializationOK = false;

            return;
        }


        /*
         * --------------------------------------------------------
         * 3. INITIALIZE HARDWARE
         *
         * IMPORTANT:
         * This happens BEFORE reading LEAVE_POINT.
         * --------------------------------------------------------
         */
        robotHardware.init(
                hardwareMap,
                true
        );


        /*
         * --------------------------------------------------------
         * 4. CREATE FOLLOWER
         * --------------------------------------------------------
         */
        follower = Constants.createFollower(
                hardwareMap
        );


        if (follower == null) {

            telemetry.addLine(
                    "FATAL ERROR: Follower is NULL"
            );

            telemetry.update();

            initializationOK = false;

            return;
        }


        /*
         * --------------------------------------------------------
         * 5. Coordinates
         * --------------------------------------------------------
         */

        double startPoseX;
        double startPoseY;

        double leavePoseX;
        double leavePoseY;

        double controlParkPoseX;
        double controlParkPoseY;

        double parkPoseX;
        double parkPoseY;


        /*
         * --------------------------------------------------------
         * SAFETY FOR NULL LEAVE_POINT
         *
         * switch(null) = NullPointerException
         * --------------------------------------------------------
         */

        if (RobotHardware.LEAVE_POINT == null) {

            /*
             * Fallback to HUMAN
             */

            telemetry.addLine(
                    "WARNING: LEAVE_POINT is NULL"
            );

            telemetry.addLine(
                    "Using HUMAN coordinates"
            );


            startPoseX = 125;
            startPoseY = 83;

            leavePoseX = 108.5;
            leavePoseY = 82.2;

            controlParkPoseX = 99.6;
            controlParkPoseY = 73.6;

            parkPoseX = 78;
            parkPoseY = 73;

        } else {

            switch (RobotHardware.LEAVE_POINT) {

                /*
                 * ================================================
                 * LOADING SIDE
                 * ================================================
                 */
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


                /*
                 * ================================================
                 * HUMAN SIDE
                 * ================================================
                 */
                default:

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
        }


        /*
         * --------------------------------------------------------
         * 6. CREATE POSES
         * --------------------------------------------------------
         */

        startPose = new Pose(
                startPoseX,
                startPoseY,
                0
        );

        leavePose = new Pose(
                leavePoseX,
                leavePoseY,
                0
        );

        parkControlPose = new Pose(
                controlParkPoseX,
                controlParkPoseY,
                0
        );

        parkPose = new Pose(
                parkPoseX,
                parkPoseY,
                0
        );


        /*
         * --------------------------------------------------------
         * 7. BUILD PATHS
         * --------------------------------------------------------
         */
        buildPaths();


        /*
         * --------------------------------------------------------
         * 8. SET INITIAL ROBOT POSITION
         * --------------------------------------------------------
         */
        follower.setPose(
                startPose
        );


        /*
         * --------------------------------------------------------
         * 9. INITIAL STATE
         * --------------------------------------------------------
         */
        pathState = -1;

        initializationOK = true;


        /*
         * --------------------------------------------------------
         * TELEMETRY
         * --------------------------------------------------------
         */

        telemetry.addLine(
                "AUTO INITIALIZATION OK"
        );

        telemetry.addData(
                "Start",
                "(%.1f, %.1f)",
                startPose.getX(),
                startPose.getY()
        );

        telemetry.addData(
                "Leave",
                "(%.1f, %.1f)",
                leavePose.getX(),
                leavePose.getY()
        );

        telemetry.addData(
                "Control",
                "(%.1f, %.1f)",
                parkControlPose.getX(),
                parkControlPose.getY()
        );

        telemetry.addData(
                "Park",
                "(%.1f, %.1f)",
                parkPose.getX(),
                parkPose.getY()
        );

        telemetry.update();
    }


    /*
     * ============================================================
     * START
     * ============================================================
     */
    @Override
    public void start() {

        /*
         * Don't start if init failed.
         */
        if (!initializationOK || follower == null) {

            telemetry.addLine(
                    "CANNOT START: initialization failed"
            );

            telemetry.update();

            return;
        }


        /*
         * State 0 will start the first path.
         */
        pathState = 0;


        /*
         * Start immediately.
         */
        statePathUpdate();
    }


    /*
     * ============================================================
     * LOOP
     * ============================================================
     */
    @Override
    public void loop() {

        /*
         * Safety
         */
        if (!initializationOK || follower == null) {

            telemetry.addLine(
                    "AUTO NOT INITIALIZED"
            );

            telemetry.update();

            return;
        }


        /*
         * Command scheduler
         */
        CommandScheduler
                .getInstance()
                .run();


        /*
         * VERY IMPORTANT:
         * Update Pedro every loop.
         */
        follower.update();


        /*
         * Update state machine.
         */
        statePathUpdate();


        /*
         * Save current pose.
         */
        RobotHardware.endPose =
                follower.getPose();


        /*
         * TELEMETRY
         */
        telemetry.addData(
                "Path State",
                pathState
        );

        telemetry.addData(
                "Follower Busy",
                follower.isBusy()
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
                "%.2f",
                follower.getPose().getHeading()
        );

        telemetry.update();
    }
}