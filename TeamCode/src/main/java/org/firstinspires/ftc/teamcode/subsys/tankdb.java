package org.firstinspires.ftc.teamcode.subsys;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class tankdb extends OpMode {

    //private final joinedTelemetry = JoinedTelemetry.
    private DcMotor Rmotor, Lmotor, Intake;
    private DcMotorEx Shooter;
    private CRServo Pollen;
    private Servo Feeder;
    private double targetvelo, minvelo;
    private boolean isshooting, isramping;

    @Override
    public void init() {
        Rmotor = hardwareMap.get(DcMotor.class, "Rmotor");
        Lmotor = hardwareMap.get(DcMotor.class, "Lmotor");
        Intake = hardwareMap.get(DcMotor.class, "Intake");
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");
        Pollen = hardwareMap.get(CRServo.class, "Pollen");
        Feeder = hardwareMap.get(Servo.class, "Feeder");

        Rmotor.setDirection(DcMotorSimple.Direction.FORWARD);
        Lmotor.setDirection(DcMotorSimple.Direction.REVERSE);
        Intake.setDirection(DcMotorSimple.Direction.REVERSE);

        targetvelo = 1100;
        minvelo = 900;

        isramping = false;
        isshooting = true;
        Feeder.setPosition(0.5);

        PIDFCoefficients pid = new PIDFCoefficients(1.27, 0.127, 0, 12.7);
        Shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pid);
    }

    @Override
    public void loop() {
        double open = 1.0, close = 0.5;
        Rmotor.setPower(this.gamepad1.left_stick_y + this.gamepad1.right_stick_x);
        Lmotor.setPower(this.gamepad1.left_stick_y - this.gamepad1.right_stick_x);

        if (this.gamepad1.right_trigger_pressed) {
            Intake.setPower(1.0);
        } else if (this.gamepad1.left_trigger_pressed) {
            Intake.setPower(-1.0);
        } else {
            Intake.setPower(0.0);
        }

        if (this.gamepad1.right_bumper && !isramping) {
            isramping = true;
        } else if (this.gamepad1.right_bumper && isramping) {
            isramping = false;
        }

        if (this.gamepad1.left_bumper && !isshooting) {
            isshooting = true;
        } else if (this.gamepad1.left_bumper && isshooting) {
            isshooting = false;
        }

            if (gamepad1.dpad_up) {
                Pollen.setPower(1.0);
            } else if (gamepad1.dpad_down) {
                Pollen.setPower(-1.0);
            } else {
                Pollen.setPower(0.0);
            }

        if(isramping){
            Shooter.setVelocity(targetvelo);
        }else {
            isshooting = false;
            Shooter.setVelocity(0);
        }

        if(isshooting){
            if (Shooter.getVelocity() >= minvelo) {
                Feeder.setPosition(open);
            } else {
                Feeder.setPosition(close);
            }
        }else{
            Feeder.setPosition(close);
        }

            telemetry.addLine("ramping = right bumper");
            telemetry.addLine("Shooting = left bumper");
            telemetry.addData("isramping", isramping);
            telemetry.addData("isshooting", isshooting);
            telemetry.addData("shootervelo", Shooter.getVelocity());
        }

    }

