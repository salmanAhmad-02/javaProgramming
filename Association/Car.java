import java.util.Objects;

public class Car {

    private String brand;
    private String name;
    private final Engine engine; 

    public Car(String brand, String name, Engine engine) {
        this.brand = brand;
        this.name = name;
        this.engine = Objects.requireNonNull(engine);
    }

    public void startCar(){
        engine.start();
    }

    public void stopCar(){
        engine.stop();
    }

    public String getCarEngine(){
       return engine.getEngineType();
    }

    public String getBrand() {
        return brand;
    }

    public String getName() {
        return name;
    }
}
