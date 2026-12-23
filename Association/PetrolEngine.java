public class PetrolEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Petrol Engine Starts");
    }

    @Override
    public void stop() {
        IO.println("Petrol Engine Stops");
    }

    @Override
    public String getEngineType() {
        return "Petrol Engine";
    }
}
