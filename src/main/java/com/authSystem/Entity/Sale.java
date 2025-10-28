package com.authSystem.Entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Sale {
	    @Id
	    @GeneratedValue(strategy = GenerationType.UUID)
	    private String saleId;

	    private LocalDateTime saleDate;

	    private double totalAmount;

	    private String handledBy; // Salesperson name or ID

	    @ManyToOne
	    @JoinColumn(name = "customer_id")
	    private Customer customer;

	    // Sale items
	    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
	    private List<SaleItem> items;

}
