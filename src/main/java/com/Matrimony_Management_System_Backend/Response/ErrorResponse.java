package com.Matrimony_Management_System_Backend.Response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {

	private int Status;
	private String message;
	private LocalDateTime timestamp;
}
