package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CasteDto {

	@NotNull(message = "Religion Id is Required")
	@Min(value = 1, message = "Religion Id must be greater than 0")
	private Integer religion_id;

	@NotBlank(message = "Caste Name is Required")
	private String caste_name;
	

    
    private Boolean isActive = true;

}
