package org.firstinspires.ftc.teamcode.Commands;

import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Drive.TeleOpMode;
import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;

public class simpleTurnCommand extends InstantCommand {
    public simpleTurnCommand(double degrees){
        super(
                if (RobotHardware.pinpoint.getHeading(AngleUnit.DEGREES) > degrees)
                ()-> TeleOpMode.rx = 1
        );
    }
}
