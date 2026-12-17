package run_time;

public class ManualCar extends Car{

    int currentGear;
    int totalGears;
    boolean clutchPressed;
    boolean handBrakeEngaged;

    public ManualCar(String name, String brand, int topSpeed, int totalGears) {
        super(name, brand, topSpeed);

        this.currentGear = 0; // Neutral
        this.totalGears = totalGears;
        this.clutchPressed = false;
        this.handBrakeEngaged = true;
    }

    public void pressClutch() {
        clutchPressed = true;
        System.out.println("Clutch pressed.");
    }

    public void releaseClutch() {
        clutchPressed = false;
        System.out.println("Clutch released.");
    }

    public void shiftGear(int gear) {

        if (!clutchPressed) {
            System.out.println("Press clutch before shifting gears.");
            return;
        }

        if (gear < 0 || gear > totalGears) {
            System.out.println("Invalid gear.");
            return;
        }

        currentGear = gear;
        System.out.println("Gear changed to: " +
                (gear == 0 ? "Neutral" : gear));
    }

    public void engageHandBrake() {
        handBrakeEngaged = true;
        System.out.println("Hand brake engaged.");
    }

    public void releaseHandBrake() {
        handBrakeEngaged = false;
        System.out.println("Hand brake released.");
    }

    @Override
    public void drive(){
        if (currentGear == 0) {
            System.out.println("Cannot drive in neutral.");
            return;
        }

        if (handBrakeEngaged) {
            System.out.println("Release hand brake first.");
            return;
        }

        if (clutchPressed) {
            System.out.println("Release clutch before driving.");
            return;
        }

        System.out.println(brand + " " + name + " is driving.");
    }

    @Override
    public void stop() {
        System.out.println(brand + " " + name + " has stopped.");
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " " + name + " is accelerating.");
    }

    public int getCurrentGear() {
        return currentGear;
    }

    public int getTotalGears() {
        return totalGears;
    }

    public boolean isClutchPressed() {
        return clutchPressed;
    }

    public boolean isHandBrakeEngaged() {
        return handBrakeEngaged;
    }

    @Override
    public void shiftGear() {
        if (!clutchPressed) {
            System.out.println("Press clutch before shifting gears.");
            return;
        }

        if (currentGear >= totalGears) {
            System.out.println("Already in the highest gear.");
            return;
        }

        currentGear++;
        System.out.println("Gear shifted to: " + currentGear);
    }

    @Override
    public void openTrunk() {
        System.out.println("Trunk of " + brand + " " + name + " is now open.");
    }

    @Override
    public void changeDrivingMode() {
        System.out.println("Manual transmission driving mode is active.");
    }
}
