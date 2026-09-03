package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class intakeMotorTest extends LinearOpMode {
    DcMotorEx intakeMotor;
    public void runOpMode(){
        intakeMotor = hardwareMap.get(DcMotorEx.class,"intake");
        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        waitForStart();
        while (opModeIsActive()){
            intakeMotor.setPower(gamepad1.left_stick_x);
        }
        telemetry.addData("power", gamepad1.left_stick_x);
        telemetry.update();
    }
}
