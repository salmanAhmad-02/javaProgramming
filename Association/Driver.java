public class Driver {
    public static void main(String[] args) {
        Car c = new Car("Tata", "Harrier", new DieselEngine());

        c.startCar();
        c.stopCar();
        System.out.println(c.getCarEngine());

        System.out.println("==========================");
        Car c1 = new Car("Tata", "Harrier", new ElectricEngine());
        System.out.println(c1.getCarEngine());
        c1.stopCar();

    }
}
