package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubcasteDto {

	 @NotNull(message = "Caste Id is Required")
	    @Min(value = 1, message = "Caste Id must be greater than 0")
	    private Integer caste_id;

	    @NotBlank(message = "Subcaste Name is Required")
	    private String subcaste_Name;

	    private Boolean isActive = true;
	    

	
}