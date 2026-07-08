package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BioDataDto {
	
	@NotNull(message = "Customer Id is Required for Biodata ")
	private int customer_id;
}
