package hierarchical;

public class Knife implements Weapon{
    private boolean isFoldable;

    Knife(boolean isFoldable){

        this.isFoldable = isFoldable;
    }

    @Override
    public void use() {
        System.out.println("Hold in hand ...");
        System.out.println("Wave knife and insert in enemy ...");   
    }

    public boolean checkFoldabe() {
        return isFoldable;
    }
}
