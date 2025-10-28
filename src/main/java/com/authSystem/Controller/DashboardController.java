package com.authSystem.Controller;


import com.authSystem.Dtos.DashboardSummaryDto;
import com.authSystem.Dtos.SalesReportDto;
import com.authSystem.Dtos.TopSellingProductDto;
import com.authSystem.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // 🔹 Dashboard Overview (Admin / Manager)
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/summary")
    public DashboardSummaryDto getDashboardSummary() {
        return dashboardService.getDashboardSummary();
    }

    // 🔹 Sales Report (Date Range)
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/sales-report")
    public List<SalesReportDto> getSalesReport(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return dashboardService.getSalesReport(startDate, endDate);
    }

    // 🔹 Top Selling Products
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/top-products")
    public List<TopSellingProductDto> getTopSellingProducts() {
        return dashboardService.getTopSellingProducts();
    }

    // 🔹 Low Stock Products
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/low-stock")
    public List<TopSellingProductDto> getLowStockProducts(@RequestParam(defaultValue = "10") int threshold) {
        return dashboardService.getLowStockProducts(threshold);
    }

    // 🔹 Total Revenue in Date Range
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/revenue")
    public double getTotalRevenue(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return dashboardService.getTotalRevenue(startDate, endDate);
    }

    // 🔹 Total Sales Count in Date Range
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/sales-count")
    public int getTotalSalesCount(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return dashboardService.getTotalSalesCount(startDate, endDate);
    }

    // 🔹 Total Products Count
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/products-count")
    public int getTotalProductsCount() {
        return dashboardService.getTotalProductsCount();
    }

    // 🔹 Low Stock Count
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_MANAGER')")
    @GetMapping("/low-stock-count")
    public int getLowStockCount() {
        return dashboardService.getLowStockCount();
    }
}
