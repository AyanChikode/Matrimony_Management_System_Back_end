package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name="admins")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Admin {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String email;
	private String password;
	private String mobile_no;
	@Enumerated(EnumType.STRING)
	private Role role = Role.ADMIN;
    private Boolean isActive = true;
    private Long otp;
    private boolean isOtpVerified;
    private String token;
	private LocalDateTime created_At;
	private LocalDateTime updated_At;

}
