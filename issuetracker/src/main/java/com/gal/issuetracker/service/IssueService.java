package com.gal.issuetracker.service;

import com.gal.issuetracker.entity.Employee;
import com.gal.issuetracker.entity.Issue;
import com.gal.issuetracker.repository.EmployeeRepository;
import com.gal.issuetracker.repository.IssueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IssueService {

    private static final Logger logger = LoggerFactory.getLogger(IssueService.class);

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Issue raiseIssue(Long employeeId, Issue issue) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null) {
            logger.error("Employee not found with ID: {}", employeeId);
            return null;
        }
        issue.setEmployee(employee);
        issue.setRaisedAt(LocalDateTime.now());
        logger.info("Raising issue for employee: {}", employee.getName());
        return issueRepository.save(issue);
    }

    // API 1
    public List<Issue> getUnresolvedIssues(Long employeeId) {
        logger.info("Fetching unresolved issues for employee ID: {}", employeeId);
        return issueRepository.findByEmployeeIdAndResolvedFalse(employeeId);
    }

    // API 2
    public List<Issue> getIssuesThisMonth() {
        LocalDateTime start = LocalDateTime.now().withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime end = LocalDateTime.now();
        logger.info("Fetching all issues raised this month");
        return issueRepository.findIssuesThisMonth(start, end);
    }
}