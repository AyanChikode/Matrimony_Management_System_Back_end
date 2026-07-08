package com.Matrimony_Management_System_Backend.service;

import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.dtos.OtpVerificationDTO;

public interface OtpVerifyService {

	EmailResponse otpVerify(OtpVerificationDTO verificationDTO);

}
