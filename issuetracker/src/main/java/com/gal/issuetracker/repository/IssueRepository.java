package com.gal.issuetracker.repository;

import com.gal.issuetracker.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    // API 1: Get unresolved issues for a specific employee
    List<Issue> findByEmployeeIdAndResolvedFalse(Long employeeId);

    // API 2: Get all issues raised this month
    @Query("SELECT i FROM Issue i WHERE i.raisedAt >= :start AND i.raisedAt <= :end")
    List<Issue> findIssuesThisMonth(@Param("start") LocalDateTime start,
                                    @Param("end") LocalDateTime end);
}