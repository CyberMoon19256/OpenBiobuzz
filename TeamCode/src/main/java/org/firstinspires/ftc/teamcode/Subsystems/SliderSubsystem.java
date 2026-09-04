package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.Hardware.RobotHardware.D;
import static org.firstinspires.ftc.teamcode.Hardware.RobotHardware.F;
import static org.firstinspires.ftc.teamcode.Hardware.RobotHardware.I;
import static org.firstinspires.ftc.teamcode.Hardware.RobotHardware.P;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
@Config
public class SliderSubsystem extends SubsystemBase {
    RobotHardware robot = RobotHardware.getInstance();

    private PIDFController controller;
    public double power;
    public int error;
    public int target;

    public int getCurrentPosition(){
        return robot.sliderMotor.getCurrentPosition();
    }
    public void setTarget(int target){
        this.target = target;
    }
    public SliderSubsystem(double P,double I,double D,double F){
        controller = new PIDFController(P,I,D,F);
        this.controller.setPIDF(P,I,D,F);
    }
    public void update(){
        target = Range.clip(target, RobotHardware.sliderMin, RobotHardware.sliderMax);
        error = target - getCurrentPosition();
        controller.setP(P);
        controller.setI(I);
        controller.setD(D);
        controller.setF(F);
        controller.setSetPoint(0);
        power = -controller.calculate(error);
        setPower(power);
    }
    public void setPower(double power){
        this.power = power;
        robot.sliderMotor.setPower(power);
    }
}
