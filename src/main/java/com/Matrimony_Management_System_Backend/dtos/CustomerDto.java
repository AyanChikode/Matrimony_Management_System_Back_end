package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CustomerDto {

    @NotBlank(message = "Customer Name is Required")
	private String customerName;

    @NotBlank(message = "Email is Required")
    @Email(message = "Enter Valid Email")
    private String email;

    @NotBlank(message = "Password is Required")
    private String password;

    @NotNull(message = "Phone Number is Required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Enter Valid 10 Digit Phone Number")
    private String phoneNo;

    private boolean isActive = true;

    private boolean isBlocked = false;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

   
}