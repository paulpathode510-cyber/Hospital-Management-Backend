package com.soft.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.soft.entity.Users;
import com.soft.repository.UserRepository;

public class CustomSecurityService implements UserDetailsService {

	@Autowired
	private UserRepository userRepo;
	
	 public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
	        // Fetch user from DB by username
		 Users user = userRepo.findByEmail(email)
				    .orElseThrow(() -> new UsernameNotFoundException(
				        "User not found with email: " + email
				    ));


	        // Return Spring Security UserDetails object
	        // We are using simple roles for now, so empty list
	        return org.springframework.security.core.userdetails.User.builder()
	                .username(user.getUsername())
	                .password(user.getPassword()) // password must be encoded in DB
	                .authorities(Collections.emptyList()) // no roles yet
	                .build();
	    }
}
