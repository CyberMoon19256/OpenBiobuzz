package tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.RobotHardware;
@TeleOp(group = "test")
public class testDriveMotor extends LinearOpMode {
    RobotHardware robot = RobotHardware.getInstance();
 //   Telemetry telemetry;
    public void runOpMode(){
        robot.init(hardwareMap, false);
        waitForStart();
        while(opModeIsActive()){
            if(gamepad1.dpad_up || gamepad1.triangle){
                robot.frontLeft.setPower(1);
            }
            else{
                robot.frontLeft.setPower(0);
            }
            if(gamepad1.dpad_left || gamepad1.circle){
                robot.backLeft.setPower(1);
            }else{
                robot.backLeft.setPower(0);
            }
            if(gamepad1.dpad_right || gamepad1.square){
                robot.frontRight.setPower(1);
            }else{
                robot.frontRight.setPower(0);
            }
            if(gamepad1.dpad_down || gamepad1.cross){
                robot.backRight.setPower(1);
            }else{
                robot.backRight.setPower(0);
            }
//            telemetry.addData("FL (up): ", robot.frontLeft.getPower());
//            telemetry.addData("BL (left): ", robot.backLeft.getPower());
//            telemetry.addData("FR (right): ", robot.frontRight.getPower());
//            telemetry.addData("BR (down): ", robot.backRight.getPower());
//            telemetry.update();

        }
    }
}
