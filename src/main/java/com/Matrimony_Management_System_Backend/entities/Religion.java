package com.Matrimony_Management_System_Backend.entities;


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
@Table(name="religions")
@Data
@AllArgsConstructor     
@NoArgsConstructor
@ToString
public class Religion {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String religion_name;

    private Boolean isActive = true;

}
