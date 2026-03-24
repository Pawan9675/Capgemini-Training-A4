package com.gal.issuetracker.repository;

import com.gal.issuetracker.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // API 3: Get names of employees who raised any issue this month
    @Query("SELECT DISTINCT e.name FROM Employee e JOIN e.issues i WHERE i.raisedAt >= :start AND i.raisedAt <= :end")
    List<String> findNamesWhoRaisedIssuesThisMonth(@Param("start") LocalDateTime start,
                                                   @Param("end") LocalDateTime end);
}