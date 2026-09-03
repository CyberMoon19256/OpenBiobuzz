package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.ConditionalCommand;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class ClawCommand extends ConditionalCommand {
    public ClawCommand(boolean state){
        super(
                new SequentialCommandGroup(
                        new InstantCommand(()-> RobotHardware.getInstance().rightClawServo.setPosition(RobotHardware.getInstance().rightClawServoOpen)),
                        new InstantCommand(()-> RobotHardware.getInstance().leftClawServo.setPosition(RobotHardware.getInstance().leftClawServoOpen))
                ),
                new SequentialCommandGroup(
                        new InstantCommand(()-> RobotHardware.getInstance().rightClawServo.setPosition(RobotHardware.getInstance().rightClawServoClosed)),
                        new InstantCommand(()-> RobotHardware.getInstance().leftClawServo.setPosition(RobotHardware.getInstance().leftClawServoClosed))
                ),
                ()-> state
        );

    }
}
