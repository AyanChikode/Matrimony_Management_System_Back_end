package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ConsultancyDto {

	 	@NotBlank(message = "Name is Required")
	    private String name;

	    @NotBlank(message = "Email is Required")
	    @Email(message = "Enter Valid Email")
	    private String email;

	    @NotNull(message = "Phone Number is Required")
	    @Pattern(regexp = "^[0-9]{10}$", message = "Enter Valid 10 Digit Phone Number")
	    private String  phoneNo;

	    @NotBlank(message = "Address is Required")
	    private String address;

	    @NotBlank(message = "Consultancy Key is Required")
	    private String consultancy_key;

	    @NotNull(message = "Created By is Required")
	    @Min(value = 1, message = "Created By must be greater than 0")
	    private Integer created_by;
	    
	    @NotBlank(message = "Password is Required")
	    @Size(min = 6, message = "Password must be at least 6 characters")
	    private String password;

	    private LocalDateTime created_At;

	    private LocalDateTime updated_At;
}
