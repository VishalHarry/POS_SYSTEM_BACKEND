package com.authSystem.repos;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.Category;
import com.authSystem.Entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, String> {
	
	  
	   
		Page<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String keyword, String keyword2,
				Pageable pageable);

		Page<Product> findByCategoryCategoryId(String categoryId, Pageable pageable);

		

}
