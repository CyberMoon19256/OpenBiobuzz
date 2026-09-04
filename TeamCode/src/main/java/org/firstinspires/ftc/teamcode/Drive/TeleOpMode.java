package org.firstinspires.ftc.teamcode.Drive;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.ConditionalCommand;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Commands.ClawCommand;
import org.firstinspires.ftc.teamcode.Commands.IntakeMotorCommand;
import org.firstinspires.ftc.teamcode.Commands.StopperServoCommand;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

@Config
@TeleOp(name = "TeleOp", group="Drive")
public class TeleOpMode extends CommandOpMode{
    int sliderTarget;
    int yReverse = 1;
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
                        new ConditionalCommand(
                                new ClawCommand(RobotHardware.clawOpen),
                                new ClawCommand(RobotHardware.clawClosed),
                                ()->robot.rightClawServo.getPosition() < 0.1
                        )
                );
        gamepadEx.getGamepadButton(GamepadKeys.Button.CROSS)
                .whenPressed(
                        new SequentialCommandGroup(
                                new StopperServoCommand(robot.stopperServoOpen),
                                new WaitCommand(100),
                                new StopperServoCommand(robot.stopperServoClosed)
                        )
                );
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_UP)
                .whenPressed(()->sliderTarget = RobotHardware.sliderMax);
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whenPressed(()->sliderTarget = RobotHardware.sliderMin);
        gamepadEx.getGamepadButton(GamepadKeys.Button.DPAD_LEFT)
                .whileHeld(
                        new IntakeMotorCommand(-1)
                )
                .whenReleased(
                        new IntakeMotorCommand(0)
                );
//        gamepadEx.getGamepadButton(GamepadKeys.Button.RIGHT_STICK_BUTTON)
//                .whenPressed(new ConditionalCommand(
//                            new InstantCommand(()-> yReverse = -1),
//                            new InstantCommand(()-> yReverse = 1),
//                            ()-> yReverse > 0
//                        )
//                );

    }
    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        x = gamepad1.left_stick_x;
        y = -gamepad1.left_stick_y;
        rx = gamepad1.right_stick_x;
        sliderTarget += (int) (RobotHardware.sliderTick * gamepad1.right_trigger);
        sliderTarget = Range.clip(sliderTarget,RobotHardware.sliderMin,RobotHardware.sliderMax);
        sliderTarget -= (int) (RobotHardware.sliderTick * gamepad1.left_trigger);
        sliderTarget = Range.clip(sliderTarget,RobotHardware.sliderMin,RobotHardware.sliderMax);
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
        robot.slider.setTarget(sliderTarget);
        robot.slider.update();
        robot.pinpoint.update();
        telemetry.update();
    }
}
