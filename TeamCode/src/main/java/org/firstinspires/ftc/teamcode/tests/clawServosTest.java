package org.firstinspires.ftc.teamcode.tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
@TeleOp(group = "test")

public class clawServosTest extends LinearOpMode {
    Servo rightClawServo;
    Servo leftClawServo;
    double r;
    double l;
    public void runOpMode(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        rightClawServo = hardwareMap.get(Servo.class, "rightClaw");
        leftClawServo = hardwareMap.get(Servo.class,"leftClaw");
        waitForStart();
        while (opModeIsActive()){
            r += gamepad1.right_stick_x;
            Range.clip(r,0,1);
            l += gamepad1.left_stick_x;
            Range.clip(l,0,1);
            rightClawServo.setPosition(r);
            leftClawServo.setPosition(l);
            telemetry.addData("rightServo", r);
            telemetry.addData("leftServo",l);
            telemetry.update();
        }
    }
}
