package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

public class sliderMotorTest extends LinearOpMode {
    DcMotorEx sliderMotor;
    int target;
    public void runOpMode(){
        sliderMotor = hardwareMap.get(DcMotorEx.class, "slider");
        sliderMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        sliderMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        waitForStart();
        while (opModeIsActive()){
            if (gamepad1.triangle){
                target += 100;
            }
            if(gamepad1.circle){
                target += 10;
            }
            if(gamepad1.cross){
                target += 1;
            }
            if (gamepad1.dpad_up){
                target -= 100;
            }
            if (gamepad1.dpad_right){
                target -= 10;
            }
            if (gamepad1.dpad_down){
                target -= 1;
            }
            sliderMotor.setTargetPosition(target);
            telemetry.addData("target", target);
            telemetry.update();
        }
    }
}
