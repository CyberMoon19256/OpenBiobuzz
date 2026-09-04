package org.firstinspires.ftc.teamcode.Drive;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Commands.ClawCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeMotorCommand;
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
    private GamepadEx gamepadEx;
    private RobotHardware robot = RobotHardware.getInstance();

    @Override
    public void initialize(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        gamepadEx = new GamepadEx(gamepad1);
        robot.init(hardwareMap, false);
        gamepadEx.getGamepadButton(GamepadKeys.Button.LEFT_BUMPER)
                .whileHeld(
                new IntakeMotorCommand(1)
        )
                .whenReleased(
                        new IntakeMotorCommand(0)
                );
        gamepadEx.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenPressed(
                        new SequentialCommandGroup(
                                new ClawCommand(!robot.clawState),
                                new InstantCommand(()-> robot.clawState = !robot.clawState)
                        )
                );
    }
    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        x = gamepad1.left_stick_x;
        y = -gamepad1.left_stick_y;
        if (gamepad1.right_trigger > 0.5) {
            rx = Range.clip(gamepad1.right_stick_x, 0, robot.headingClip);
        }else{
            rx = gamepad1.right_stick_x;
        }
        frontLeftPower = (y + x + rx) ;
        backLeftPower = (y - x + rx) ;
        frontRightPower = (y - x - rx) ;
        backRightPower = (y + x - rx) ;
        robot.frontLeft.setPower(frontLeftPower);
        robot.backLeft.setPower(backLeftPower);
        robot.frontRight.setPower(frontRightPower);
        robot.backRight.setPower(backRightPower);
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
