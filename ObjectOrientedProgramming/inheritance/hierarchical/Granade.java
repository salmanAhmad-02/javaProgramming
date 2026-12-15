package hierarchical;

public class Granade implements Weapon{
    private double blastRadius;
    private boolean isPinPulled;

    public Granade(){}

    public Granade(double blastRadius, boolean isPinPulled) {
        this.blastRadius = blastRadius;
        this.isPinPulled = isPinPulled;
    }

    public double getBlastRadius() {

        return blastRadius;
    }

    public boolean isPinPulled() {
        return isPinPulled;
    }

    public void pullPin(){

        this.isPinPulled = true;
    }
    @Override
    public void use(){
        System.out.println("Pull the pin");
        pullPin();
        System.out.println("Move " + getBlastRadius() + " meters away from the grenade!");
        System.out.println("Boooooooooooom");
    }
}
