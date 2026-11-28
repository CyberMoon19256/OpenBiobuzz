package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.ConditionalCommand;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class ClawCommand extends SequentialCommandGroup {
    public ClawCommand(double position){
        super(
            new InstantCommand(()->RobotHardware.getInstance().rightClawServo.setPosition(position)),
            new InstantCommand(()->RobotHardware.getInstance().leftClawServo.setPosition(position))
        );

    }
}
