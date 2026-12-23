public class Car {

    private String brand;
    private String name;
    private Engine e;

    public Car(String brand, String name, Engine e) {
        this.brand = brand;
        this.name = name;
        this.e = e;
    }

    public void startCar(){
        e.start();
    }

    public void stopCar(){
        e.stop();
    }

    public String getCarEngine(){
       return e.getEngineType();
    }

    public String getBrand() {
        return brand;
    }

    public String getName() {
        return name;
    }
}
