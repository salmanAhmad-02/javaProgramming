import java.time.LocalDate;
import java.time.Period;

public class Employee {
    private LocalDate dob;
    private String name;
    private double salary;


    public Employee(String name, LocalDate dob, double salary) { 
        setName(name);
        setDob(dob);
        setSalary(salary);
    }

    public void setName(String name){
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (!name.matches("[a-zA-Z]+([ '-][a-zA-Z]+)*")) {
            throw new IllegalArgumentException("Invalid name.");
        }
        this.name = name;

    }

    public void setDob(LocalDate dob) {
        if (dob == null) {
            throw new IllegalArgumentException("Date of birth cannot be null.");
        }

        int age = Period.between(dob, LocalDate.now()).getYears();

        if (age < 18 || age > 65) {
            throw new IllegalArgumentException("Age must be between 18 and 65!");
        }
        this.dob = dob;
    }

    public void setSalary(double salary) {

        if (!Double.isFinite(salary) || salary <= 0) {
            throw new IllegalArgumentException("Invalid salary.");
        }

        this.salary = salary;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
    
    public int getAge(){
        return Period.between(dob, LocalDate.now()).getYears();
    }
}
