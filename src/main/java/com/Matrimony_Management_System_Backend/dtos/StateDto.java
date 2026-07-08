package com.Matrimony_Management_System_Backend.dtos;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StateDto {

	@NotBlank(message = "State Name is Required")
    private String name;

}
