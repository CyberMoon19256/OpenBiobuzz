package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class LeavePointHuman extends LinearOpMode {
    @Override
    public void runOpMode()
    {
        RobotHardware.LEAVE_POINT = RobotHardware.leavePoint.HUMAN;

        waitForStart();
        while(opModeIsActive())
        {
            telemetry.addData("ALLIANCE_COLOR = ",  RobotHardware.LEAVE_POINT);
            telemetry.update();
        }
    }
}
