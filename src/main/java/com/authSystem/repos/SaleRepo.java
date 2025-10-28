package com.authSystem.repos;



import java.time.LocalDateTime;
import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;

import com.authSystem.Dtos.SaleItemDto;
import com.authSystem.Entity.Sale;

public interface SaleRepo extends JpaRepository<Sale, String> {

	Collection<SaleItemDto> findBySaleDateBetween(LocalDateTime start, LocalDateTime end);
    // Optional: findByHandledBy, findBySaleDateBetween etc.
}

