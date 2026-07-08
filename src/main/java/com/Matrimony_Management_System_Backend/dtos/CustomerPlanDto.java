package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerPlanDto {

    @NotNull(message = "Customer Id is Required")
    @Min(value = 1, message = "Customer Id must be greater than 0")
    private Integer customer_id;

    @NotNull(message = "Plan Id is Required")
    @Min(value = 1, message = "Plan Id must be greater than 0")
    private Integer plan_id;

    @NotNull(message = "Start Date is Required")
    private LocalDate start_date;

    @NotNull(message = "Expiry Date is Required")
    private LocalDate expiry_date;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @NotBlank(message = "Status is Required")
    private String status;
}