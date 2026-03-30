package org.firstinspires.ftc.teamcode;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class RobotHardware{
    public GoBildaPinpointDriver pinpoint;
    Telemetry telemetry;
    private static RobotHardware instance = null;
    public static RobotHardware getInstance(){
        if(instance == null){
            instance = new RobotHardware();
        }
        return instance;
    }
    public DcMotorEx frontLeft;
    public DcMotorEx backLeft;
    public DcMotorEx frontRight;
    public DcMotorEx backRight;
    public void init(HardwareMap hardwareMap, boolean isAuto) {
//        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pp");
//        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
//        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        //!PE STRAFER ROTILE SUNT PUSE IN DIAGONALA NU IN X
        frontLeft = hardwareMap.get(DcMotorEx.class, "fl");
        frontLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        //0ofrontLeft.setDirection(DcMotorEx.Direction.REVERSE);

        backLeft = hardwareMap.get(DcMotorEx.class, "bl");
        backLeft.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setDirection(DcMotorEx.Direction.REVERSE);

        frontRight = hardwareMap.get(DcMotorEx.class, "fr");
        frontRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        //frontRight.setDirection(DcMotorEx.Direction.REVERSE);

        backRight = hardwareMap.get(DcMotorEx.class, "br");
        backRight.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setDirection(DcMotorEx.Direction.REVERSE);

    }
}
