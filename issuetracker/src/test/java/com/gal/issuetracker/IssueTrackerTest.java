package com.gal.issuetracker;

import com.gal.issuetracker.entity.Issue;
import com.gal.issuetracker.entity.Employee;
import com.gal.issuetracker.service.IssueService;
import com.gal.issuetracker.service.EmployeeService;
import com.gal.issuetracker.controller.IssueController;
import com.gal.issuetracker.controller.EmployeeController;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = {IssueController.class, EmployeeController.class})
public class IssueTrackerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IssueService issueService;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    // Helper to make a dummy issue
    private Issue makeIssue(Long id, boolean resolved) {
        Issue issue = new Issue();
        issue.setId(id);
        issue.setDescription("Some issue");
        issue.setCategory("CLOUD_ISSUE");
        issue.setResolved(resolved);
        return issue;
    }

    // ── API 1: Unresolved issues for an employee ──────────────────────────────

    // Test 1: Returns unresolved issues when they exist
    @Test
    public void test_getUnresolved_returnsIssues() throws Exception {
        List<Issue> list = Arrays.asList(makeIssue(1L, false), makeIssue(2L, false));
        Mockito.when(issueService.getUnresolvedIssues(1L)).thenReturn(list);

        mockMvc.perform(get("/api/issues/employee/1/unresolved"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].resolved").value(false));
    }

    // Test 2: Returns empty list when no unresolved issues
    @Test
    public void test_getUnresolved_empty() throws Exception {
        Mockito.when(issueService.getUnresolvedIssues(2L)).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/issues/employee/2/unresolved"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // Test 3: All returned issues have resolved = false
    @Test
    public void test_getUnresolved_allAreUnresolved() throws Exception {
        List<Issue> list = List.of(makeIssue(3L, false));
        Mockito.when(issueService.getUnresolvedIssues(3L)).thenReturn(list);

        mockMvc.perform(get("/api/issues/employee/3/unresolved"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].resolved").value(false));
    }

    // ── API 2: All issues this month ──────────────────────────────────────────

    // Test 4: Returns all issues this month
    @Test
    public void test_getThisMonth_returnsIssues() throws Exception {
        List<Issue> list = Arrays.asList(makeIssue(10L, false), makeIssue(11L, true));
        Mockito.when(issueService.getIssuesThisMonth()).thenReturn(list);

        mockMvc.perform(get("/api/issues/this-month"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    // Test 5: Returns empty list when no issues this month
    @Test
    public void test_getThisMonth_empty() throws Exception {
        Mockito.when(issueService.getIssuesThisMonth()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/issues/this-month"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // ── API 3: Employee names who raised issues this month ────────────────────

    // Test 6: Returns names when employees raised issues
    @Test
    public void test_getNamesThisMonth_returnsNames() throws Exception {
        List<String> names = Arrays.asList("Alice", "Bob");
        Mockito.when(employeeService.getNamesWhoRaisedIssuesThisMonth()).thenReturn(names);

        mockMvc.perform(get("/api/employees/raised-issues-this-month"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0]").value("Alice"))
                .andExpect(jsonPath("$[1]").value("Bob"));
    }

    // Test 7: Returns empty list when no issues raised this month
    @Test
    public void test_getNamesThisMonth_empty() throws Exception {
        Mockito.when(employeeService.getNamesWhoRaisedIssuesThisMonth()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/employees/raised-issues-this-month"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // ── Bonus: POST tests ─────────────────────────────────────────────────────

    // Test 8: Add a new employee
    @Test
    public void test_addEmployee() throws Exception {
        Employee emp = new Employee();
        emp.setId(1L);
        emp.setName("Alice");
        emp.setEmail("alice@company.com");
        Mockito.when(employeeService.saveEmployee(any(Employee.class))).thenReturn(emp);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(emp)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice"));
    }

    // Test 9: Raise a new issue
    @Test
    public void test_raiseIssue() throws Exception {
        Issue issue = makeIssue(1L, false);
        Mockito.when(issueService.raiseIssue(eq(1L), any(Issue.class))).thenReturn(issue);

        mockMvc.perform(post("/api/issues/employee/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(issue)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.category").value("CLOUD_ISSUE"));
    }
}