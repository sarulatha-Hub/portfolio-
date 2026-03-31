package com.portfolio.Saru_portfolio;

import com.portfolio.Saru_portfolio.Project; // Ensure this matches your Project class
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}
