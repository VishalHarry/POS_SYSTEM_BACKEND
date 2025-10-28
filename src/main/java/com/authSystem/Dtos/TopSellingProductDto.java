package com.authSystem.Dtos;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TopSellingProductDto {
    private String productId;
    private String productName;
    private int quantitySold;
    private int totalSold;
    private  ProductDto productDto;
}
