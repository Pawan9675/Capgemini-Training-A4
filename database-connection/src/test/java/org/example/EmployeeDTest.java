package org.example;

import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;

public class EmployeeDTest {
    @Test
    void testPrintAllEmployees(){
        EmployeeDao dao = new EmployeeDao();
        try{
            dao.printAllEmployees();
        }catch (Exception e){
            e.printStackTrace();
            fail("exception "+e);
        }
    }

    @Test
    void testGetEmployeeById() {
        EmployeeDao dao = new EmployeeDao();
        try {
            dao.getEmployeeById(1000);
        }
        catch (Exception e) {
            e.printStackTrace();
            fail("exception " + e);
        }
    }

    @Test
    void testGetConnection() {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            System.out.println(connection);
            assertNotNull(connection);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Test
    void testAddEmployee() {
        EmployeeDao dao = new EmployeeDao();
        try {

            Employee emp = new Employee(
                    1000,
                    "Pawan",
                    "Singh",
                    "pawankumarsingh3333@gmail.com",
                    "9675154072",
                    java.sql.Date.valueOf("2024-01-10"),
                    "Software Engineer",
                    60000.0,
                    null,
                    10
            );
            dao.addEmployee(emp);
        } catch (Exception e) {
            e.printStackTrace();
            fail("exception " + e);
        }
    }

    @Test
    void  testDeleteEmployee() {
        EmployeeDao dao = new EmployeeDao();
        try {
            dao.deleteEmployee(1000);
        } catch (SQLException e) {
            e.printStackTrace();;
        }
    }

    @Test
    void testUpdateEmployee() {
        EmployeeDao dao = new EmployeeDao();
        try {
            dao.updateEmployee(1000, "Naman", "Kumar");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
