package com.authSystem.Dtos;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummaryDto {
    private double totalRevenue;
    private int totalSales;
    private int totalProducts;
    private int lowStockCount;
}
