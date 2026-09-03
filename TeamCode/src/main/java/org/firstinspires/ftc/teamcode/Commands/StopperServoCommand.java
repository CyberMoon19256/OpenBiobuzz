package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class StopperServoCommand extends InstantCommand {
    public StopperServoCommand(double target){
        super(
            ()-> RobotHardware.getInstance().stopperServo.setPosition(target)
        );
    }
}
