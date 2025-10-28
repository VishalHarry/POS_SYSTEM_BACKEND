package com.authSystem.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockLogs {
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
	private String stockLogId;
	 @ManyToOne
	 @JoinColumn(name = "stock_id", nullable = false)
	 private Stock stock;
	private int quantityChange;
	private String reason;
	private LocalDateTime lodDate;
	private String handleBy;
	 private String actionType;

}
