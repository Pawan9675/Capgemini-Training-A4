package org.example;

import java.sql.*;

public class EmployeeDao {
    public void  printAllEmployees() throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM employee");

            while (resultSet.next() == true) {
                int empid = resultSet.getInt(1);
                String stringEmpid = resultSet.getString(1);
                int empid2 = resultSet.getInt("employee_id");

                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString("last_name");
                System.out.println(empid + "\t" + firstName + " " + lastName);
            }
        } finally {
            System.out.println("Done");;
        }
     }

    public void getEmployeeById(int id) throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM employee WHERE employee_id = " + id);

            if (resultSet.next() == true) {
                int empid = resultSet.getInt(1);
                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString(3);
                String managerID = resultSet.getString(9);
                System.out.println(empid + "\t" + firstName + " " + lastName + "\n" + "Manager ID: " + managerID);
            } else {
                System.out.println("Employee not found");
            }
        } finally {
            System.out.println("Done");
        }
    }

    public void addEmployee(Employee emp) throws SQLException {

        Connection connection = null;

        try {
            connection = DBConnection.getConnection();
            String query = "INSERT INTO employee VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getFirstName());
            ps.setString(3, emp.getLastName());
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getPhoneNumber());
            ps.setDate(6, emp.getHireDate());
            ps.setString(7, emp.getJobTitle());
            ps.setDouble(8, emp.getSalary());
            ps.setObject(9, emp.getManagerId());
            ps.setObject(10, emp.getDepartmentId());

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated == 1) {
                System.out.println("Employee Added Successfully");
            } else {
                System.out.println("Insert Failed");
            }
        } finally {
            System.out.println("Done");
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            String query = "DELETE FROM employee WHERE employee_id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if (row == 1) {
                System.out.println("Employee deleted successfully");
            } else {
                System.out.println("Employee not found");
            }
        } finally {
            System.out.println("Done");
        }
    }

    public void updateEmployee(int id, String fName, String lName) throws SQLException {
        Connection connection = null;

        try {
            connection = DBConnection.getConnection();
            String query = "UPDATE employee SET first_name = ?, last_name = ? WHERE employee_id = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, fName);
            ps.setString(2, lName);
            ps.setInt(3, id);


            int row = ps.executeUpdate();

            if (row == 1) {
                System.out.println("Employee updated successfully");
            } else {
                System.out.println("Employee not found");
            }
        } finally {
            System.out.println("Done");
        }
    }

}
