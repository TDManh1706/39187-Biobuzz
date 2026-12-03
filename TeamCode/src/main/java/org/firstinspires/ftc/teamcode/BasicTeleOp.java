package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Basic TeleOp", group = "Competition")
public class BasicTeleOp extends LinearOpMode {
    private final Drivetrain drivetrain = new Drivetrain();

    @Override
    public void runOpMode() {
        drivetrain.init(hardwareMap);

        telemetry.addLine("Basic TeleOp ready");
        telemetry.addLine("Left stick: drive/strafe | Right stick X: turn | A: stop");
        telemetry.update();

        waitForStart();

        try {
            while (opModeIsActive()) {
                if (gamepad1.a) {
                    drivetrain.stop();
                } else {
                    double forward = -gamepad1.left_stick_y;
                    double strafe = gamepad1.left_stick_x;
                    double turn = gamepad1.right_stick_x;
                    drivetrain.driveRobotCentric(forward, strafe, turn);
                }

                telemetry.addData("Forward", "%.2f", -gamepad1.left_stick_y);
                telemetry.addData("Strafe", "%.2f", gamepad1.left_stick_x);
                telemetry.addData("Turn", "%.2f", gamepad1.right_stick_x);
                telemetry.addData("Stop", gamepad1.a ? "ON" : "off");
                telemetry.update();

                idle();
            }
        } finally {
            drivetrain.stop();
        }
    }
}
