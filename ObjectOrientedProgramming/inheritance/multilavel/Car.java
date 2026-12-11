package multilavel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Car {

    private String carName;
    private String brand;
    private LocalDate manufactureDate;

    private static final DateTimeFormatter FORM = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Car(String carName, String brand, LocalDate manufactureDate) {
        this.carName = carName;
        this.brand = brand;
        this.manufactureDate = manufactureDate;
    }
    public void displayInfo(){
        System.out.println("Car Name: " + carName);
        System.out.println("Brand: " + brand);
        System.out.println("Manufacture Date: " + manufactureDate.format(FORM));
    }
}
