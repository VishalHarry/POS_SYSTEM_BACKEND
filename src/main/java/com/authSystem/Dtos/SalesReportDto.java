package com.authSystem.Dtos;


import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalesReportDto {
    private LocalDate reportDate;
    private double dailyRevenue;
    private int dailySales;
}

