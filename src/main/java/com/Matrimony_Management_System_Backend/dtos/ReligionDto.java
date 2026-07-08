package com.Matrimony_Management_System_Backend.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReligionDto {
	
	 @NotBlank(message = "Religion Name is Required")
    private String religion_name;

    private Boolean isActive = true;

}
