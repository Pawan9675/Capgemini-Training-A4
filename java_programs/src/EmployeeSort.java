import java.util.*;

public class EmployeeSort {
    static class Employee {
        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<Employee>();
        list.add(new Employee(1, "Pawan"));
        list.add(new Employee(2, "Pushpa"));
        list.add(new Employee(3, "Rahul"));
        list.add(new Employee(4, "Manish"));
        list.add(new Employee(5, "Viraj"));

        for (Employee e : list) {
            System.out.println(e.name);
        }

        list.sort((e1, e2) -> e1.name.compareTo(e2.name));

        for (Employee e : list) {
            System.out.println(e.name);
        }

    }
}
