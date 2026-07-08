package com.Matrimony_Management_System_Backend.entities;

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
@Table(name="districts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class District {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	
	private int id;
	private String name;
	
	@ManyToOne
	@JoinColumn(name="state_id")
	@JsonIgnoreProperties(value = "state_id", allowSetters = true)
	private State state_id;
	
}
