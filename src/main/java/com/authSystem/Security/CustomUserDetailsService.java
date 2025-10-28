package com.authSystem.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.authSystem.Entity.User;
import com.authSystem.repos.UserRepo;
@Service
public class CustomUserDetailsService implements UserDetailsService {
	@Autowired
	private UserRepo userRepo;

	 @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        Optional<User> userOpt = userRepo.findByUserName(username);
	        if (!userOpt.isPresent()) {
	            throw new UsernameNotFoundException("User not found with username: " + username);
	        }
	        return new CustomUserDetails(userOpt.get());
	    }

}
