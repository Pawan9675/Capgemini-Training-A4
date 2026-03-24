package com.gal.issuetracker.controller;

import com.gal.issuetracker.entity.Employee;
import com.gal.issuetracker.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;

    // Add a new employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        logger.info("POST /api/employees called");
        return employeeService.saveEmployee(employee);
    }

    // API 3 - Get names of employees who raised issues this month
    @GetMapping("/raised-issues-this-month")
    public List<String> getNamesThisMonth() {
        logger.info("GET /api/employees/raised-issues-this-month called");
        return employeeService.getNamesWhoRaisedIssuesThisMonth();
    }
}