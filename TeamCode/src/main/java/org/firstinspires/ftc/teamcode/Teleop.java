package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "teleop")
public class Teleop extends OpMode {

    private DriveBase driveBase;

    @Override
    public void init(){
        driveBase = new DriveBase();

        driveBase.init(hardwareMap);
    }

    @Override
    public void loop(){
        driveBase.moveForwardBackward(gamepad1.left_stick_y);
        driveBase.turn(gamepad1.right_stick_x);
    }

}
