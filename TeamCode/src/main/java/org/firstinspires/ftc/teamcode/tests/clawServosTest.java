package org.firstinspires.ftc.teamcode.tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

@TeleOp(group = "test")

public class clawServosTest extends LinearOpMode {
    Servo rightClawServo;
    Servo leftClawServo;
    double r = 0;
    public void runOpMode(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        rightClawServo = hardwareMap.get(Servo.class, "rightClaw");
        leftClawServo = hardwareMap.get(Servo.class,"leftClaw");
        waitForStart();
        while (opModeIsActive()){
            if(gamepad1.triangle)
            {
                r = RobotHardware.getInstance().clawOpen;
            }
            if (gamepad1.cross){
                r = 0;
            }
            if (gamepad1.square){
                r = RobotHardware.clawClosed;
            }
            r += gamepad1.right_stick_x * 0.0001;
            r = Range.clip(r,0,0.8);
            rightClawServo.setPosition(r);
            leftClawServo.setPosition(r);
            telemetry.addData("rightServo", rightClawServo.getPosition());
            telemetry.addData("leftServo", leftClawServo.getPosition());
            telemetry.addData("r", r);
            telemetry.update();
        }
    }
}
