package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private int id;
	
	private String customerName;
	
	@Column(unique = true)
	private String email;

    private String password;

    private String phoneNo; 

    private Boolean isActive = true;

    @Column(name="is_blocked")
    private Boolean isBlocked = false;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

	private String token;
	
    private Long otp;
    private boolean isOtpVerified;
		
	@Enumerated(EnumType.STRING)
	private Role role = Role.CUSTOMER;
	
	

	    
	
	
}
