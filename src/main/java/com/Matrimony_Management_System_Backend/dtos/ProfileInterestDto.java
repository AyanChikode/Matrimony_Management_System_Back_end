package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProfileInterestDto {
	

    @NotNull(message = "From Customer ID is required")
    private int from_customer_id;

    @NotNull(message = "To Customer ID is required")
    private int to_customer_id;

    @NotBlank(message = "Status is required")
    @Size(min = 2, max = 20, message = "Status must be between 2 and 20 characters (e.g., PENDING, ACCEPTED, REJECTED)")
    private String status;

}
