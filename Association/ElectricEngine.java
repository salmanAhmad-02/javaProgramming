public class ElectricEngine implements  Engine{

    @Override
    public void start() {
        System.out.println("Electric Engine Starts");
    }

    @Override
    public void stop() {
        IO.println("Electric Engine Stops");
    }

    @Override
    public String getEngineType() {
        return "Electric Engine";
    }
}
