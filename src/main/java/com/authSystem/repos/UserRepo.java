package com.authSystem.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.authSystem.Entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, String> {
	Optional<User> findByUserName(String userName);

}
