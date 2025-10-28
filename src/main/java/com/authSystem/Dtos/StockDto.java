package com.authSystem.Dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockDto {
	    private String stockId;
	    private ProductDto product;     
	    private int quantity;            
	    private int lowStockThreshold;   
	    private boolean lowStockAlert;      
	    private LocalDateTime lastUpdated; 
	    private String updatedBy;
	    private String productId;

}
