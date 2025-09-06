package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name="Circle", group="Team")
public class Circle extends LinearOpMode {
    @Override
    public void runOpMode() {
        // Initialize the hardware variables. Assume two drive motors: left_drive and right_drive
        DcMotor leftDrive = hardwareMap.get(DcMotor.class, "left_drive");
        DcMotor rightDrive = hardwareMap.get(DcMotor.class, "right_drive");

        // Reverse the right motor if necessary
        rightDrive.setDirection(DcMotor.Direction.REVERSE);

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        // Wait for the game to start (driver presses PLAY)
        waitForStart();

        // Drive in a circle: left motor at full power, right motor at half power
        leftDrive.setPower(1.0);
        rightDrive.setPower(0.5);

        // Continue driving in a circle until stop is requested
        while (opModeIsActive()) {
            telemetry.addData("Path", "Driving in a circle");
            telemetry.update();
        }

        // Stop all motion
        leftDrive.setPower(0);
        rightDrive.setPower(0);
    }
}

