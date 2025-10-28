package com.authSystem.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.PriceHistoryList;
import com.authSystem.Entity.Product;

@Repository
public interface PriceHistoryRepo extends JpaRepository<PriceHistoryList,String> {
	

	List<PriceHistoryList> findByProduct(Product product);
}
