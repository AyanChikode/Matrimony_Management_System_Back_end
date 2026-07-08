package com.Matrimony_Management_System_Backend.dtos;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TalukaDto {

	@NotBlank(message = "Taluka Name is Required")
	private String name;
	
	@NotNull(message = "District Id is Required")
	@Min(value = 1, message = "District Id must be greater than 0")
	private Integer district_id;
}
