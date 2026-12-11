package org.firstinspires.ftc.teamcode.subsys;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class testblocker extends OpMode {
    private Servo Feeder;
    @Override
    public void init(){
        Feeder = hardwareMap.get(Servo.class,"Feeder");
        telemetry.addData("Pos",Feeder.getPosition());
    }
    @Override
    public void loop(){
        telemetry.addData("Pos",Feeder.getPosition());
    }
}
