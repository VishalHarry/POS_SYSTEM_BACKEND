package com.authSystem.repos;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.Stock;
import com.authSystem.Entity.StockLogs;

@Repository
public interface StockLogRepo extends JpaRepository<StockLogs, String>{
	  // Find all logs for a particular stock
    List<StockLogs> findByStock(Stock stock);

    

	Optional<Stock> findByActionTypeIgnoreCase(String type);



	Optional<Stock> findByLodDateBetween(LocalDateTime start, LocalDateTime end);
}
