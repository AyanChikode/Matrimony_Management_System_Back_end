package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotBlank;

public class AuthDto {

	@NotBlank(message ="Email must Required...")
	private String email;
	@NotBlank(message = "Password is  required....")
	private String password;
}
