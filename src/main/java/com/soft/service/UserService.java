package com.soft.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.soft.dto.RequestUserRegistrationDTO;
import com.soft.entity.Users;
import com.soft.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository urepo;

	public UserService(UserRepository urepo) {
		this.urepo = urepo;
	}
	
	public String registerUser(RequestUserRegistrationDTO registrationDTO) {
		
		if(urepo.existsByEmail(registrationDTO.getEmail())) {
			return "Email Exists";
		}
		
		Users user = new Users();
		user.setAddress(registrationDTO.getAddress());
		user.setName(registrationDTO.getName());
		user.setEmail(registrationDTO.getEmail());
		user.setPassword(registrationDTO.getPassword());
		user.setAddress(registrationDTO.getAddress());
		user.setLanguagePreference(registrationDTO.getLanguagePreference());
		user.setGender(registrationDTO.getGender());
		user.setMobileNumber(registrationDTO.getPhoneNumber());
		user.setCreationTime(LocalDateTime.now());
		user.setRole("User");
		
		urepo.save(user);
		
		return "Successfully added";

	}
}
