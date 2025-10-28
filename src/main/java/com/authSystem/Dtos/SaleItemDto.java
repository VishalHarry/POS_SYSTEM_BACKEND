package com.authSystem.Dtos;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaleItemDto {

    private String saleItemId;
    private ProductDto product; 
    private String productId;// Product details
    private int quantity;
    private double price;       // Price per unit at time of sale
    private double total;       // quantity * price
}

