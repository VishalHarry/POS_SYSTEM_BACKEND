package com.authSystem.repos;



import org.springframework.data.jpa.repository.JpaRepository;
import com.authSystem.Entity.SalesReport;
import java.time.LocalDate;
import java.util.List;

public interface SalesReportRepo extends JpaRepository<SalesReport, String> {
    List<SalesReport> findByReportDateBetween(LocalDate start, LocalDate end);
}

