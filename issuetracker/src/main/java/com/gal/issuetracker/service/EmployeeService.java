package com.gal.issuetracker.service;

import com.gal.issuetracker.entity.Employee;
import com.gal.issuetracker.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        logger.info("Saving employee: {}", employee.getName());
        return employeeRepository.save(employee);
    }

    // API 3
    public List<String> getNamesWhoRaisedIssuesThisMonth() {
        LocalDateTime start = LocalDateTime.now().withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime end = LocalDateTime.now();
        logger.info("Fetching employee names who raised issues this month");
        return employeeRepository.findNamesWhoRaisedIssuesThisMonth(start, end);
    }
}