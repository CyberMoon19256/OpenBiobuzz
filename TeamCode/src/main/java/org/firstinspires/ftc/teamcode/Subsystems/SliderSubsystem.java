package org.firstinspires.ftc.teamcode.Subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.Hardware.RobotHardware;
@Config
public class SliderSubsystem extends SubsystemBase {
    RobotHardware robot = RobotHardware.getInstance();

    public static double P = 0;
    public static double I = 0;
    public static double D = 0;
    public static double F = 0;
    private PIDFController controller = new PIDFController(P,I,D,F);
    public double power;
    public int error;
    public int target;

    public int getCurrentPosition(){
        return robot.sliderMotor.getCurrentPosition();
    }
    public void setTarget(int target){
        this.target = target;
    }
    public void update(){
        error = target - getCurrentPosition();
        controller.setP(P);
        controller.setI(I);
        controller.setD(D);
        controller.setF(F);
        controller.setSetPoint(0);
        power = controller.calculate(error);
        setPower(power);
    }
    public void setPower(double power){
        this.power = power;
        robot.sliderMotor.setPower(power);
    }
}
