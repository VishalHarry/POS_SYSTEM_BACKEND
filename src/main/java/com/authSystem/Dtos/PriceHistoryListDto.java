package com.authSystem.Dtos;

import java.time.LocalDateTime;

import com.authSystem.Entity.Product;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PriceHistoryListDto {

    private String priceHistoryListId;
    private double oldPrice;
    private double newPrice;
    private LocalDateTime changeDate;
    private ProductDto product;

}
