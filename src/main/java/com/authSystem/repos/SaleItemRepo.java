package com.authSystem.repos;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.authSystem.Entity.SaleItem;
import com.authSystem.Entity.Sale;

public interface SaleItemRepo extends JpaRepository<SaleItem, String> {
    List<SaleItem> findBySale(Sale sale);
}
