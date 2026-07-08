package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AdminDto {

	 @NotBlank(message = "Name is Required")
	    private String customerName;

	    @NotBlank(message = "Email is Required")
	    @Email(message = "Enter Valid Email")
	    private String email;

	    @NotBlank(message = "Password is Required")
	    @Size(min = 6, message = "Password must be at least 6 characters")
	    private String password;

	    @NotNull(message = "Mobile Number is Required")
	    @Pattern(regexp = "^[0-9]{10}$", message = "Enter Valid 10 Digit Mobile Number")
	    private String phoneNo;
	    
	    private String token;
	    
	    private Boolean isActive = true;


	private LocalDateTime created_At;
	private LocalDateTime updated_At;
}
