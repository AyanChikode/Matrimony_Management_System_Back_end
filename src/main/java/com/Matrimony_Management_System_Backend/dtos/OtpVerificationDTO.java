package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OtpVerificationDTO {
	
	@NotBlank(message = "Email is Required....!")
	private String email;

	@NotNull(message = "Otp is Required...!")
	private Long otp;

}
