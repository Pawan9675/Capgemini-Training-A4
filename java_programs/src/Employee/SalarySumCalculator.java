package Employee;

import java.util.List;

public class SalarySumCalculator {

    public static void main(String[] args) {
        List<Employee> employees = EmployeeRepository.getEmployees();
        double totalSalary = 0;
        for (Employee emp : employees) {
            totalSalary += emp.getSalary();
        }

        System.out.println("Total Salary of All Employees: " + totalSalary);
    }
}