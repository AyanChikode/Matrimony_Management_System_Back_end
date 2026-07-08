package com.Matrimony_Management_System_Backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.Response.JwtResponse;
import com.Matrimony_Management_System_Backend.Response.LoginResponce;
import com.Matrimony_Management_System_Backend.dtos.EmailRequestDTO;
import com.Matrimony_Management_System_Backend.dtos.LoginRequest;
import com.Matrimony_Management_System_Backend.dtos.OtpVerificationDTO;
import com.Matrimony_Management_System_Backend.service.AuthService;
import com.Matrimony_Management_System_Backend.service.EmailSendService;
import com.Matrimony_Management_System_Backend.service.OtpVerifyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin()
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @Autowired    
    private EmailSendService emailSendService;
    
    
    @Autowired
    private OtpVerifyService otpVerifyService;

    @PostMapping("/customer/login")
    public JwtResponse customerLogin(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.CustomerLogin(loginRequest);
    }
    
    @PostMapping("/admin/login")
    public JwtResponse AdminLogin(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.AdminLogin(loginRequest);
    }
    
//    @PostMapping("/consultancy/login")
//    public JwtResponse ConsultancyLogin(@Valid @RequestBody LoginRequest loginRequest) {
//        return authService.ConsultancyLogin(loginRequest);
//    }
    
    @PostMapping("/mailSend")
	EmailResponse sendMail(@Valid @RequestBody EmailRequestDTO emailRequestDTO) {
		 return emailSendService.adminmail(emailRequestDTO);
}
    @PostMapping("/customer/mailSend")
    public EmailResponse customerMail(
            @Valid @RequestBody EmailRequestDTO emailRequestDTO) {

        return emailSendService.customermail(emailRequestDTO);
    }
    
    @PostMapping("/otp-verify")
	EmailResponse otpverify(@Valid @RequestBody OtpVerificationDTO otpVerificationDTO) {
		return otpVerifyService.otpVerify(otpVerificationDTO);
		
	}
}