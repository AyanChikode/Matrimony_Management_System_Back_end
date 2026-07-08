package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDate;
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
@Table(name="customerplans")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomerPlan {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
    @ManyToOne
	@JoinColumn(name = "customer_id")
	@JsonIgnoreProperties(value = "customer_id", allowSetters = true)
    private Customer customer_id;

    @ManyToOne
	@JoinColumn(name = "plan_id")
	@JsonIgnoreProperties(value = "plan_id", allowSetters = true)
    private Plan plan_id;
    
    private LocalDate start_date;

    private LocalDate expiry_date;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
    
    private String status;

}
