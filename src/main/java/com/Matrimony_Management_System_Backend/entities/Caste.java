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
@Table(name="castes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Caste {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
	@JoinColumn(name = "religion_id")
	@JsonIgnoreProperties(value = "religion_id", allowSetters = true)
    private Religion religion_id;

    private String caste_name;

    private Boolean isActive = true;
    private LocalDateTime Created_At;
    private LocalDateTime Updated_At;

}
