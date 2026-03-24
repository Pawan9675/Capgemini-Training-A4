package com.gal.issuetracker.controller;

import com.gal.issuetracker.entity.Issue;
import com.gal.issuetracker.service.IssueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private static final Logger logger = LoggerFactory.getLogger(IssueController.class);

    @Autowired
    private IssueService issueService;

    // Raise a new issue for an employee
    @PostMapping("/employee/{employeeId}")
    public Issue raiseIssue(@PathVariable Long employeeId, @RequestBody Issue issue) {
        logger.info("POST /api/issues/employee/{} called", employeeId);
        return issueService.raiseIssue(employeeId, issue);
    }

    // API 1 - Get unresolved issues for a specific employee
    @GetMapping("/employee/{employeeId}/unresolved")
    public List<Issue> getUnresolved(@PathVariable Long employeeId) {
        logger.info("GET /api/issues/employee/{}/unresolved called", employeeId);
        return issueService.getUnresolvedIssues(employeeId);
    }

    // API 2 - Get all issues raised this month
    @GetMapping("/this-month")
    public List<Issue> getThisMonth() {
        logger.info("GET /api/issues/this-month called");
        return issueService.getIssuesThisMonth();
    }
}