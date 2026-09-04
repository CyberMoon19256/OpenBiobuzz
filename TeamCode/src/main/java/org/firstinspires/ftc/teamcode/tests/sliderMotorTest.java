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

public class sliderMotorTest extends LinearOpMode {
    DcMotor sliderMotor;
    double power = 0;
    public void runOpMode(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        sliderMotor = hardwareMap.get(DcMotor.class, "slider");
        sliderMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sliderMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        waitForStart();
        while (opModeIsActive()){
            power -= gamepad1.left_stick_y * 0.001;
            if(gamepad1.triangle) power += 0.005;
            if(gamepad1.square) power += 0.01;
            if(gamepad1.cross) power = 0;
            if(gamepad1.dpad_up) power -= 0.005;
            if(gamepad1.dpad_left) power -= 0.01;
            power = Range.clip(power,-1,1);
            sliderMotor.setPower(power);
            telemetry.addData("motorPos", sliderMotor.getCurrentPosition());
            telemetry.addData("power",power);
            telemetry.update();
        }
    }
}
