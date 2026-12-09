import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EmplyeeDriver {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Salil", LocalDate.of(2002, 06, 24), 35000.50);
        Employee emp2 = new Employee("Mahi", LocalDate.of(2001, 06, 24), 35000.50);

        System.out.println(emp1.getAge());
        System.out.println(emp2.getAge());


        emp1.setName("Harshit");
        System.out.println(emp1.getName());

        DateTimeFormatter style = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(emp1.getDob().format(style));
        System.out.println(emp2.getDob().format(style));

        //emp1.setSalary(-50000);//led exception on test 


    }
}
