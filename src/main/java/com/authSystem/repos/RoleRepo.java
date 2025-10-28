package com.authSystem.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.Role;

@Repository
public interface RoleRepo extends JpaRepository<Role, String> {
	 Optional<Role> findByName(String name);
}
