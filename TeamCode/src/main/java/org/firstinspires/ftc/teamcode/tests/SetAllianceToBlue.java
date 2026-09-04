package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class SetAllianceToBlue extends LinearOpMode {

    @Override
    public void runOpMode()
    {
        RobotHardware.ALLIANCE = RobotHardware.alliance.BLUE;

        waitForStart();
        while(opModeIsActive())
        {
            telemetry.addData("ALLIANCE_COLOR = ",  RobotHardware.ALLIANCE);
            telemetry.update();
        }
    }
}
