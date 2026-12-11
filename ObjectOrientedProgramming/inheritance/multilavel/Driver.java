package multilavel;

import java.time.Duration;
import java.time.LocalDate;

public class Driver {

    public static void main(String[] args) {
        SelfDrivingElectricCar car = new SelfDrivingElectricCar(
            "Model S",
            "Tesla",
            LocalDate.of(2025, 5, 10),
            75,
            550, 
            Duration.ofHours(6),
            300,
            12
        );

        car.displayInfo();
        car.displayBatteryStatus();
        car.chargeBattery(Duration.ofHours(2));
        System.out.println(car.isAutoPilotEnabled());
        car.enableAutopilot();
        System.out.println(car.isAutoPilotEnabled());
        car.disableAutopilot();     
        System.out.println(car.getBateryCapacity());
    }
}
