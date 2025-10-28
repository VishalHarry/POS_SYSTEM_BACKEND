package com.authSystem.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaleDto {
    private String saleId;
    private LocalDateTime saleDate;
    private double totalAmount;
    private String handledBy; // Salesperson name or ID
    private String customerId; // 🔗 Link to Customer
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private List<SaleItemDto> items;
}
