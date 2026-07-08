package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VillageDto {

    @NotBlank(message = "Village Name is Required")
    private String name;

    @NotNull(message = "Taluka Id is Required")
    @Min(value = 1, message = "Taluka Id must be greater than 0")
    private Integer taluka_id;
    
    private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}