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
public class Stock {
	 @Id
	 @GeneratedValue(strategy = GenerationType.UUID)
	private String stockId;
	 @ManyToOne
	 @JoinColumn(name = "product_id", nullable = false)
	private  Product product;
	private int quantity;
	private boolean lowStockAlert;
	private LocalDateTime lastUpdated; 
    private String updatedBy;
    private int lowStockThreshold;

}
