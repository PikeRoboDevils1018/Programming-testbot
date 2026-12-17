package frc.robot;

import com.revrobotics.RelativeEncoder;

public class Cabinet{
    private RelativeEncoder leftEncoder;
    private Robot robot;

    public Cabinet(Robot robot) {
        // this.leftEncoder = givenLeftEncoder;
        this.robot = robot;
    }
        public void turnLeft(){
            LeftLead.set(-0.25);

        }
    
        public boolean overXft(double x) {
          double dist = leftEncoder.getPosition() * 2/5 * Math.PI ;
      if (dist >= x *12)
      {return true;
      } else {
        return false;
      }
     };

}