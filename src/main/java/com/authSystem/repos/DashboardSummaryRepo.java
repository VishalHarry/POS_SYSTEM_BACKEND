package com.authSystem.repos;



import org.springframework.data.jpa.repository.JpaRepository;
import com.authSystem.Entity.DashboardSummary;

public interface DashboardSummaryRepo extends JpaRepository<DashboardSummary, String> {}
