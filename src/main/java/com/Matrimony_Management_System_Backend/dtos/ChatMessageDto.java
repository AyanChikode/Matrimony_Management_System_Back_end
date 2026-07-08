package com.Matrimony_Management_System_Backend.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChatMessageDto {

    @NotNull
    private Integer senderId;

    @NotNull
    private Integer receiverId;

    @NotBlank
    private String message;

}
