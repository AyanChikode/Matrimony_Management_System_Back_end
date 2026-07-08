package com.Matrimony_Management_System_Backend.Response;

import java.time.LocalDateTime;

import com.Matrimony_Management_System_Backend.entities.Role;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {

	private int id;
	
	private String customerName;
	
	private String email;

    private String password;

    private String phoneNo; 

	private String token;
	
	private String role;

    private String message;
}