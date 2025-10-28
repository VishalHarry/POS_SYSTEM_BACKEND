package com.authSystem.repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.Product;
import com.authSystem.Entity.Stock;

@Repository
public interface StockRepo extends JpaRepository<Stock, String> {
	 // Find stock by product
    Optional<Stock> findByProduct(Product product);

    // Fetch all low-stock items
    List<Stock> findByQuantityLessThanEqual(int threshold);

    // Fetch stock by product ID (useful for joining with product table)
    Optional<Stock> findByProductProductId(String productId);

	
}
