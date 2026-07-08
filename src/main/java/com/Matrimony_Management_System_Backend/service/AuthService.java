package com.Matrimony_Management_System_Backend.service;

import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.Response.JwtResponse;
import com.Matrimony_Management_System_Backend.dtos.LoginRequest;
import com.Matrimony_Management_System_Backend.dtos.PasswordresetDto;

public interface AuthService {

	JwtResponse CustomerLogin(LoginRequest loginRequest);
	JwtResponse AdminLogin(LoginRequest loginRequest);
//	JwtResponse ConsultancyLogin(LoginRequest loginRequest);
	EmailResponse passwordReset(PasswordresetDto passwordresetDto);

}
