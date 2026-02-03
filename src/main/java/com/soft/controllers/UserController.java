package com.soft.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.soft.dto.RequestUserRegistrationDTO;
import com.soft.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	private final UserService uservice;

	public UserController(UserService uservice) {
		this.uservice = uservice;
	}
	
	@PostMapping("/register-user")
	public String registerUser(@RequestBody RequestUserRegistrationDTO dto) {
		return uservice.registerUser(dto);
	}
	

}
