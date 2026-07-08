package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DistrictDto {

    @NotBlank(message = "District Name is Required")
    private String name;

    @NotNull(message = "State Id is Required")
    @Min(value = 1, message = "State Id must be greater than 0")
    private int state_id;
}