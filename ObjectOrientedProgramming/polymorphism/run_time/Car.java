package run_time;

public abstract class Car implements Vehicle{

    String name;
    String brand;
    int topSpeed;

    public Car(String name, String brand, int topSpeed){

        this.name = name;
        this.brand = brand;
        this.topSpeed = topSpeed;
    }
    public abstract void shiftGear();

    public abstract void openTrunk();

    public abstract void changeDrivingMode();
}
