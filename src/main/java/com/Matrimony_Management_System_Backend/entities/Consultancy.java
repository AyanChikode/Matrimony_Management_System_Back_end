package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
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
@Table(name="consultancies")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class Consultancy {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String email;
	private String phoneNo;
	private String address;
	private String Password;
	
	@Enumerated(EnumType.STRING)
	private Role role = Role.CONSULTANCY;
	
	@Column(unique = true)
	private String consultancy_key;
	private Boolean isActive = true;
	private int created_by;
	private LocalDateTime created_At;
	private LocalDateTime updated_At;
	
}
