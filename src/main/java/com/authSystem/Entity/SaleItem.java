package com.authSystem.Entity;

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
public class SaleItem {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.UUID)
	    private String saleItemId;

	    private int quantity;

	    private double price; // Price per unit at the time of sale

	    private double total; // quantity * price

	    @ManyToOne
	    @JoinColumn(name = "sale_id", nullable = false)
	    private Sale sale;

	    @ManyToOne
	    @JoinColumn(name = "product_id", nullable = false)
	    private Product product;

}
