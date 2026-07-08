package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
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
@Table(name ="subcastes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Subcaste {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	@JoinColumn(name="caste_id")
	@JsonIgnoreProperties(value = "caste_id", allowSetters = true)
	private Caste caste_id;
	
	private String subcaste_Name;
	private Boolean isActive = true;
	private LocalDateTime created_At;
	private LocalDateTime updatedAt;
}
