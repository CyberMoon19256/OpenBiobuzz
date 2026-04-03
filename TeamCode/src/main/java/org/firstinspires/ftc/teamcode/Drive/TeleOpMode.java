package org.firstinspires.ftc.teamcode.Drive;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Commands.simpleTurnCommand;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

@Config
@TeleOp(name = "TeleOp", group="Drive")
public class TeleOpMode extends CommandOpMode{
    //Telemetry telemetry;
    double x;
    double y;
    double rx;
    double frontLeftPower;
    double backLeftPower;
    double frontRightPower;
    double backRightPower;
    double denominator;
    private GamepadEx gamepadEx;
    private RobotHardware robot = RobotHardware.getInstance();

    @Override
    public void initialize(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        robot.init(hardwareMap, false);
        gamepadEx = new GamepadEx(gamepad1);
        gamepadEx.getGamepadButton(GamepadKeys.Button.CROSS)
                 .whileHeld(new simpleTurnCommand(RobotHardware.servoOpen))
                 .whenReleased(new simpleTurnCommand(RobotHardware.servoClosed));
        waitForStart();
    }
    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        x = gamepad1.left_stick_x;
        y = -gamepad1.left_stick_y;
        rx = gamepad1.right_stick_x;
        denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        frontLeftPower = (y + x + rx) / denominator;
        backLeftPower = (y - x + rx) / denominator;
        frontRightPower = (y - x - rx) / denominator;
        backRightPower = (y + x - rx) / denominator;
        robot.frontLeft.setPower(frontLeftPower);
        robot.backLeft.setPower(backLeftPower);
        robot.frontRight.setPower(frontRightPower);
        robot.backRight.setPower(backRightPower);
        telemetry.addData("X: ", robot.pinpoint.getPosX(DistanceUnit.INCH));
        telemetry.addData("Y: ", robot.pinpoint.getPosY(DistanceUnit.INCH));
        telemetry.addData("Servopos: ", robot.servo.getPosition());
        robot.pinpoint.update();
        telemetry.update();
    }
}
