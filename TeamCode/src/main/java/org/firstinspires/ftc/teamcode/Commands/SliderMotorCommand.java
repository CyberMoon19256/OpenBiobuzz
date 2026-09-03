package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class SliderMotorCommand extends InstantCommand {
    public SliderMotorCommand(int target){
        super(
                ()-> RobotHardware.getInstance().sliderMotor.setTargetPosition(target)
        );
    }
}
