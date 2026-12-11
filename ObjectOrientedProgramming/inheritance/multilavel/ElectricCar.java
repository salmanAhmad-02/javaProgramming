package multilavel;

import java.time.Duration;
import java.time.LocalDate;

public class ElectricCar extends Car{

    private int batteryPercentage;
    private double bateryCapacity;
    private int range;
    private Duration chargingTime;
    private int motorPower;

    public ElectricCar(String carName, String brand, LocalDate manufactureDate,
            double bateryCapacity, int range, Duration chargingTime, int motorPower) {
        super(carName, brand, manufactureDate);
        this.bateryCapacity = bateryCapacity;
        this.range = range;
        this.chargingTime = chargingTime;
        this.motorPower = motorPower;
    }

    public void displayBatteryStatus(){
        System.out.println("Battery Status: " + batteryPercentage + "%");
    }
    public void chargeBattery(Duration duration){

        double totalChargingHours = chargingTime.toMinutes() / 60.0;
        double providedHours = duration.toMinutes() / 60.0;

        double chargingPercentage = (providedHours / totalChargingHours) * 100;

        batteryPercentage = (int) Math.min(100, batteryPercentage + chargingPercentage);

        displayBatteryStatus();
    }

    public double getBateryCapacity() {
        return bateryCapacity;
    }

    public int getRange() {
        return range;
    }

    public int getMotorPower() {
        return motorPower;
    }    
}
