package run_time;

public class AutomaticCar extends Car {

    String transmissionMode;
    boolean cruiseControlEnabled;
    boolean autoHoldEnabled;
    String drivingMode;

    public AutomaticCar(String name, String brand, int topSpeed, String transmissionMode,String drivingMode) {

        super(name, brand, topSpeed);
        this.transmissionMode = transmissionMode;
        this.cruiseControlEnabled = false;
        this.autoHoldEnabled = false;
        this.drivingMode = drivingMode;
    }    
}