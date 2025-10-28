package com.authSystem.repos;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.Category;

@Repository
public interface CategoryRepo extends JpaRepository<Category, String>{
	Page<Category> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

}
