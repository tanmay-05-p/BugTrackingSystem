package com.bugtracking.web.repository;

import com.bugtracking.web.model.Bug;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BugRepository extends JpaRepository<Bug, Integer> {

    List<Bug> findByTitleContainingIgnoreCase(String title);

    @Query("""
        SELECT b FROM Bug b
        WHERE (:severity IS NULL OR b.severity = :severity)
        AND (:status IS NULL OR b.status = :status)
    """)
    List<Bug> filterBugs(
            @Param("severity") String severity,
            @Param("status") String status
    );

    long countByStatus(String status);
}