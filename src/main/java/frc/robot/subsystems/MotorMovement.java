
package frc.robot.subsystems;

import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class MotorMovement extends SubsystemBase {

    private final TalonFX talonFXMotor = new TalonFX(1);
  public MotorMovement() {
    TalonFXConfiguration talonFXMotorConfig = new TalonFXConfiguration();
    talonFXMotorConfig.withCurrentLimits(new CurrentLimitsConfigs()
    .withSupplyCurrentLimit(40)
    .withSupplyCurrentLimitEnable(true) );

    talonFXMotor.getConfigurator().apply(talonFXMotorConfig); } 

  public void setmMotor(double speed) {
    talonFXMotor.set(speed);
  }
  public void motorStop() {
    talonFXMotor.set(0.0);
  }
  @Override public void periodic() {
   
  } 
}
