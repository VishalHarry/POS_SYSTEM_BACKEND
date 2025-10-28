package com.authSystem.repos;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.authSystem.Entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, String> {
	 Optional<Customer> findByEmail(String email);
	    Optional<Customer> findByPhone(String phone);
}
