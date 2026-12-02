//MAIN GOAL:Make motor spin one way using controller, other way, and stop moving with different inputs.

package frc.robot.subsystems;
//tells it where the file belongs in the project\\

import com.ctre.phoenix6.hardware.TalonFX;

import com.ctre.phoenix6.controls.DutyCycleOut;
//impots TalonFX class from the library to use for the motor controller\\
import com.ctre.phoenix6.controls.NeutralOut;
//How much power is being sent and which direction\\
import edu.wpi.first.wpilibj2.command.SubsystemBase;
//Variable FOR neutral control\\

public class MotorTestingSubsystem extends SubsystemBase {
    private final TalonFX motor = new TalonFX(1);
    //creates a new instance of the TalonFX class and assigns it to the variable TestMotor\\
  //1 = CAN ID (i believe)\\


    private final DutyCycleOut forward = new DutyCycleOut(0.3);
    //Created new variable ("forward") and basically requests motor control to go forwards"\\

    private final DutyCycleOut reverse = new DutyCycleOut(-0.3);
    //Basically identical to the code above but makes it go the other way or reverse\\
    private final NeutralOut neutral = new NeutralOut();
    //Again, the same thing but for neutral\\

    public void spinForward() {
        motor.setControl(forward);
    }

    public void spinReverse() {
        motor.setControl(reverse);
    }

    public void stop() {
        motor.setControl(neutral);
    }
}

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorTestingSubsystem;

public class ForwardCommand extends Command {
    private final MotorTestingSubsystem subsystem;

    public ForwardCommand(MotorTestingSubsystem s) {
        subsystem = s;
        addRequirements(s);
    }

    @Override
    public void initialize() {
        subsystem.spinForward();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorTestingSubsystem;

public class ReverseCommand extends Command {
    private final MotorTestingSubsystem subsystem;

    public ReverseCommand(MotorTestingSubsystem s) {
        subsystem = s;
        addRequirements(s);
    }

    @Override
    public void initialize() {
        subsystem.spinReverse();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorTestingSubsystem;

public class NeutralCommand extends Command {
    private final MotorTestingSubsystem subsystem;

    public NeutralCommand(MotorTestingSubsystem s) {
        subsystem = s;
        addRequirements(s);
    }

    @Override
    public void initialize() {
        subsystem.stop();
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}

package frc.robot;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.MotorTestingSubsystem;
import frc.robot.commands.ForwardCommand;
import frc.robot.commands.ReverseCommand;
import frc.robot.commands.NeutralCommand;

public class RobotContainer {
    private final CommandXboxController controller = new CommandXboxController(0);
    private final MotorTestingSubsystem motor = new MotorTestingSubsystem();

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        controller.b().onTrue(new ForwardCommand(motor));   // B = forward\\

        controller.x().onTrue(new ReverseCommand(motor));   // X = Reverse\\
      
        controller.a().onTrue(new NeutralCommand(motor));   // A = neutral or stop\\
    }
}

//i lowk spent 5 hours of my life on this, was it worth it? heck yea 🥹\\