package com.authSystem.Service;



import com.authSystem.Dtos.DashboardSummaryDto;
import com.authSystem.Dtos.SalesReportDto;
import com.authSystem.Dtos.TopSellingProductDto;

import java.time.LocalDate;
import java.util.List;

public interface DashboardService {

    // 🔹 Get overall dashboard summary (total sales, revenue, products, low stock)
    DashboardSummaryDto getDashboardSummary();

    // 🔹 Get sales reports between two dates (daily/monthly)
    List<SalesReportDto> getSalesReport(LocalDate startDate, LocalDate endDate);

    // 🔹 Get top N selling products
    List<TopSellingProductDto> getTopSellingProducts();

    // 🔹 Get low stock products for alert
    List<TopSellingProductDto> getLowStockProducts(int threshold);

    // 🔹 Get total revenue in a specific period
    double getTotalRevenue(LocalDate startDate, LocalDate endDate);

    // 🔹 Get total number of sales in a period
    int getTotalSalesCount(LocalDate startDate, LocalDate endDate);

    // 🔹 Get total number of products in inventory
    int getTotalProductsCount();

    // 🔹 Get total low stock count
    int getLowStockCount();
}

