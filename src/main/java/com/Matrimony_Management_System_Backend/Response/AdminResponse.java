package com.Matrimony_Management_System_Backend.Response;

import java.time.LocalDateTime;

import com.Matrimony_Management_System_Backend.entities.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AdminResponse {
	
	private int id; 
	private String name;
	private String email;
	private String password;
	private String role; 
    private Boolean isActive = true;
    private String token;
    private String message;
	private LocalDateTime created_At;
	private LocalDateTime updated_At;

}
