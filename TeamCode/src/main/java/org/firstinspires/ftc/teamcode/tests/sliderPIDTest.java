package org.firstinspires.ftc.teamcode.tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
@TeleOp(group = "test")
public class sliderPIDTest extends LinearOpMode {
    private RobotHardware robot= RobotHardware.getInstance();
    int target = 0;
    public void runOpMode(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        robot.init(hardwareMap,false);
        waitForStart();
        while(opModeIsActive()){
            if(gamepad1.right_stick_x > 0.01) target += RobotHardware.sliderTick;
            if(gamepad1.triangle) target = RobotHardware.sliderMax;
            if(gamepad1.cross) target = RobotHardware.sliderMin;
            if(gamepad1.circle) target = 1000;
            target = Range.clip(target, 0,RobotHardware.sliderMax);
            robot.slider.setTarget(target);
            robot.slider.update();
            telemetry.addData("target", target);
            telemetry.addData("motorPos", robot.sliderMotor.getCurrentPosition());
            telemetry.update();
        }
    }
}
