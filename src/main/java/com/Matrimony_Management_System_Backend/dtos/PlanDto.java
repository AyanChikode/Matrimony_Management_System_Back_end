package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PlanDto {

    @NotBlank(message = "Plan Name is Required")
    private String plan_name;

    @NotNull(message = "Price is Required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Double price;

    @NotNull(message = "Duration Days is Required")
    @Min(value = 1, message = "Duration Days must be greater than 0")
    private Integer duration_days;

    private Boolean isActive = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @NotBlank(message = "Description is Required")
    private String Description;
}