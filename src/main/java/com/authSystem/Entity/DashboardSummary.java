package com.authSystem.Entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id; // single row, can be "summary" for reference
    private double totalRevenue;
    private int totalSales;
    private int totalProducts;
    private int lowStockCount;
}
