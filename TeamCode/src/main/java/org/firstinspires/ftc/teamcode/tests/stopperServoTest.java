package org.firstinspires.ftc.teamcode.tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

@TeleOp(group = "test")
public class stopperServoTest extends LinearOpMode {
    public Servo stopperServo;
    double r;
    public void runOpMode() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        stopperServo = hardwareMap.get(Servo.class, "stopper");
        waitForStart();
        while (opModeIsActive()){
            r = gamepad1.right_stick_x * 0.01;
            Range.clip(r,0,1);
            stopperServo.setPosition(r);
            telemetry.addData("pos", r);
            telemetry.update();
        }
    }
}
