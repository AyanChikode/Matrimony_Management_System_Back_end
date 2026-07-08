package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name="plans")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Plan {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String plan_name;

    private double price;

    private int duration_days;

    private Boolean isActive = true;

    private LocalDateTime created_At;

    private LocalDateTime updated_At;
    
    private String Description;

}
