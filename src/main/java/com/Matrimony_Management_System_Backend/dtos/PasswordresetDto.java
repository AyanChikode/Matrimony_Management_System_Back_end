package com.Matrimony_Management_System_Backend.dtos;

import lombok.Data;

@Data
public class PasswordresetDto {
	
	
	private String email;
	
	private String newPassword;

}
