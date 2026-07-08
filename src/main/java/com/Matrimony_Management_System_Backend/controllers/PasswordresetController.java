package com.Matrimony_Management_System_Backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.dtos.PasswordresetDto;
import com.Matrimony_Management_System_Backend.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/password-reset")
@CrossOrigin
public class PasswordresetController {
	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/newpassword")
	EmailResponse passwordReset(@Valid @RequestBody PasswordresetDto passwordresetDto) {
		
		return authService.passwordReset(passwordresetDto);
	}

}
