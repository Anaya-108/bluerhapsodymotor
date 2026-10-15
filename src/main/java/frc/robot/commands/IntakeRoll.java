
package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intake;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class IntakeRoll extends Command {

  private Intake IntakeRun;
  /** Creates a new IntakeRoll. */
  public IntakeRoll(Intake IntakeRun) {
    this.IntakeRun = IntakeRun;
    addRequirements(this.IntakeRun);
    
    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  
  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
   IntakeRun.setIntakeSetpoint(140); // grab setpoint later
   IntakeRun.setIntakeRollerSpeed(-1);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}