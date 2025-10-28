package com.authSystem.Dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockLogDto {
	 private String stockLogId;
	    private int quantityChanged; 
	    private String reason;       
	    private LocalDateTime logDate;
	    private String handledBy;    
	    private String actionType;
	    private StockDto stock;  
}
