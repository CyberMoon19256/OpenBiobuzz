package org.firstinspires.ftc.teamcode;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import org.firstinspires.ftc.robotcore.external.Telemetry;

@Config
@TeleOp(name = "TeleOp", group="Drive")
public class TeleOpMode extends CommandOpMode{
    Telemetry telemetry;
    double x;
    double y;
    double rx;
    double frontLeftPower;
    double backLeftPower;
    double frontRightPower;
    double backRightPower;
    double denominator;
    private RobotHardware robot = RobotHardware.getInstance();

    @Override
    public void initialize(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        robot.init(hardwareMap, telemetry, false);
        waitForStart();
    }
    @Override
    public void run(){
        CommandScheduler.getInstance().run();
        x = gamepad1.left_stick_x * 1.1;
        y = -gamepad1.right_stick_y;
        rx = gamepad1.right_stick_x;
        denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        frontLeftPower = (y + x + rx) / denominator;
        backLeftPower = (y - x + rx) / denominator;
        frontRightPower = (y - x - rx) / denominator;
        backRightPower = (y + x - rx) / denominator;
        robot.frontLeft.setPower(frontLeftPower);
        robot.backLeft.setPower(backLeftPower);
        robot.backRight.setPower(backRightPower);
        robot.backRight.setPower(backLeftPower);
    }
}
