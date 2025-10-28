package com.authSystem.repos;


import org.springframework.data.jpa.repository.JpaRepository;
import com.authSystem.Entity.TopSellingProduct;
import java.util.List;

public interface TopSellingProductRepo extends JpaRepository<TopSellingProduct, String> {
    List<TopSellingProduct> findTop5ByOrderByQuantitySoldDesc();
}
