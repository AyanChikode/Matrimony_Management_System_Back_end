package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmailRequestDTO {
	
	@NotBlank
	private String email;

}
