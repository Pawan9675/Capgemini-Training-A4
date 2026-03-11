import java.util.function.Consumer;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class ConsumerExample {
    public static void main(String[] args) {

        Employee employee = new Employee(101, "Pawan");

        Consumer<Employee> printEmployee = e -> {
            System.out.println("ID: " + e.id);
            System.out.println("Name: " + e.name);
        };

        printEmployee.accept(employee);
    }
}