package com.Matrimony_Management_System_Backend.entities;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customerprofiles")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerProfile {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    @ManyToOne
		@JoinColumn(name = "customer_id")
		@JsonIgnoreProperties(value = "customer_id", allowSetters = true)
	    private Customer customer_id;

	    private String customerName;

	    private Integer age;

	    private String gender;

	    private String education;

	    private String occupation;
	    
	    
	    @Lob
	    @Column(columnDefinition = "LONGTEXT")
	    private String profilePhoto;

	    @ManyToOne
	   	@JoinColumn(name = "religion_id")
	   	@JsonIgnoreProperties(value = "religion_id", allowSetters = true)
	    private Religion religion_id;
	    
	    @ManyToOne
	   	@JoinColumn(name = "cast_id")
	   	@JsonIgnoreProperties(value = "cast_id", allowSetters = true)
	    private Caste caste_id;
	    
	    @ManyToOne
	   	@JoinColumn(name = "subcaste_id")
	   	@JsonIgnoreProperties(value = "subcaste_id", allowSetters = true)
	    private Subcaste subcaste_id;

	    @ManyToOne
		@JoinColumn(name = "state_id")
		@JsonIgnoreProperties(value = "state_id", allowSetters = true)
	    private State state_id;

	    @ManyToOne
		@JoinColumn(name = "district_id")
		@JsonIgnoreProperties(value = "district_id", allowSetters = true)
	    private District district_id;

	    @ManyToOne
		@JoinColumn(name = "taluka_id")
		@JsonIgnoreProperties(value = "taluka_id", allowSetters = true)
	    private Taluka taluka_id;

	    @ManyToOne
		@JoinColumn(name = "village_id")
		@JsonIgnoreProperties(value = "village_id", allowSetters = true)
	    private Village village_id;
	    
	  
	    private String maritalStatus;

	    private String bio;

	    private LocalDateTime createdAt;

	    private LocalDateTime updatedAt;
	    
	    private String height;

		private Double income;
	    
		private String phoneNo;
		
		private String city;

}
