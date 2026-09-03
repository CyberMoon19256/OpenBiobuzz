package org.firstinspires.ftc.teamcode.Drive;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

@Config
@TeleOp(name = "TeleOp", group="Drive")
public class TeleOpMode extends CommandOpMode{
    double x;
    double y;
    double rx;
    double frontLeftPower;
    double backLeftPower;
    double frontRightPower;
    double backRightPower;
    double loopTime;
    int lastTag = 0;
    LLResult llResult;
    private GamepadEx gamepadEx;
    private RobotHardware robot = RobotHardware.getInstance();

    @Override
    public void initialize(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        robot.init(hardwareMap, false);
        waitForStart();

    }
    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        x = gamepad1.left_stick_x;
        y = -gamepad1.left_stick_y;
        rx = gamepad1.right_stick_x;
        frontLeftPower = (y + x + rx) ;
        backLeftPower = (y - x + rx) ;
        frontRightPower = (y - x - rx) ;
        backRightPower = (y + x - rx) ;
        robot.frontLeft.setPower(frontLeftPower);
        robot.backLeft.setPower(backLeftPower);
        robot.frontRight.setPower(frontRightPower);
        robot.backRight.setPower(backRightPower);
        llResult = robot.limelight.getLatestResult();
        if (llResult != null && llResult.isValid()){
            lastTag = llResult.getFiducialResults().get(0).getFiducialId();
        }
        double loop = System.nanoTime();
        telemetry.addData("X ", robot.pinpoint.getPosX(DistanceUnit.INCH));
        telemetry.addData("Y ", robot.pinpoint.getPosY(DistanceUnit.INCH));
        telemetry.addData("heading",robot.pinpoint.getHeading(AngleUnit.DEGREES));
        telemetry.addData("hz ", 1000000000 / (loop - loopTime));
        loopTime = loop;
        robot.pinpoint.update();
        telemetry.update();
    }
}
