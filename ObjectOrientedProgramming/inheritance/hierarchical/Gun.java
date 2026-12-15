package hierarchical;

public class Gun implements Weapon {

    private String model;
    private int ammoCount;
    private boolean isSafetyOn;

    public Gun(){}

    public void use(){
        System.out.println("Hold the gun in hand");
        System.out.println("Load the ammo ");
        if (isReadyToFire()){
            System.out.println("Push the trigger ...");
        }else{
            System.out.println("Off safety mode and reload ammo ");
        }
    }

    public Gun(String model, int ammoCount, boolean isSafetyOn) {
        this.model = model;
        this.ammoCount = ammoCount;
        this.isSafetyOn = isSafetyOn;
    }

    public String getModel() {
        return model;
    }

    public int getAmmoCount() {
        return ammoCount;
    }

    public boolean isReadyToFire() {
        return !isSafetyOn && ammoCount > 0;
    }
}
