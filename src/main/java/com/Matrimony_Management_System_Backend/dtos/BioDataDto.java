package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BioDataDto {

    @NotNull(message = "Profile Id is Required")
    private Integer profileId;

}