package multilavel;

import java.time.Duration;
import java.time.LocalDate;

public class SelfDrivingElectricCar extends ElectricCar{

    private boolean autoPilotEnabled;
    private int sensorCount;

    public SelfDrivingElectricCar(String carName, String brand, LocalDate manufactureDate,
            double bateryCapacity, int range, Duration chargingTime, int motorPower, int sensorCount) {
        super(carName, brand, manufactureDate,  bateryCapacity, range, chargingTime, motorPower);
        this.sensorCount = sensorCount;
    }

    public void enableAutopilot(){
        autoPilotEnabled = true;
    }

    public void disableAutopilot(){
        autoPilotEnabled = false;
    }

    public boolean isAutoPilotEnabled() {
        return autoPilotEnabled;
    }

    public int getSensorCount() {
        return sensorCount;
    }
}
