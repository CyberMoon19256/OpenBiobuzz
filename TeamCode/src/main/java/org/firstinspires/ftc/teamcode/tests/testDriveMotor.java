package org.firstinspires.ftc.teamcode.tests;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
@TeleOp(group = "test")
public class testDriveMotor extends LinearOpMode {
//    Telemetry telemetry;
    DcMotorEx frontLeft;
    DcMotorEx backLeft;
    DcMotorEx frontRight;
    DcMotorEx backRight;
    RobotHardware robot = RobotHardware.getInstance();
    public void runOpMode(){
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        frontLeft = hardwareMap.get(DcMotorEx.class, "fl");
        frontLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        frontLeft.setDirection(DcMotorEx.Direction.REVERSE);

        backLeft = hardwareMap.get(DcMotorEx.class, "bl");
        backLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        backLeft.setDirection(DcMotorEx.Direction.REVERSE);

        frontRight = hardwareMap.get(DcMotorEx.class, "fr");
        frontRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setDirection(DcMotorEx.Direction.REVERSE);

        backRight = hardwareMap.get(DcMotorEx.class, "br");
        backRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setDirection(DcMotorEx.Direction.REVERSE);
        robot.init(hardwareMap,false);
        waitForStart();
        while(opModeIsActive()){
            if(gamepad1.dpad_up){
                frontLeft.setPower(1);
            } else if (gamepad1.triangle) {
                frontLeft.setPower(-1);
            } else{
                frontLeft.setPower(0);
            }
            if(gamepad1.dpad_left){
                backLeft.setPower(1);
            } else if (gamepad1.circle) {
                backLeft.setPower(-1);
            } else{
                backLeft.setPower(0);
            }
            if(gamepad1.dpad_right){
                frontRight.setPower(1);
            } else if (gamepad1.square) {
                frontRight.setPower(-1);
            } else{
                frontRight.setPower(0);
            }
            if(gamepad1.dpad_down){
                backRight.setPower(1);
            } else if (gamepad1.cross) {
                backRight.setPower(-1);
            } else{
                backRight.setPower(0);
            }
//            telemetry.addData("FL (up): ", frontLeft.getPower());
//            telemetry.addData("BL (left): ", backLeft.getPower());
//            telemetry.addData("FR (right): ", frontRight.getPower());
//            telemetry.addData("BR (down): ", backRight.getPower());
//            telemetry.update();

        }
    }
}
