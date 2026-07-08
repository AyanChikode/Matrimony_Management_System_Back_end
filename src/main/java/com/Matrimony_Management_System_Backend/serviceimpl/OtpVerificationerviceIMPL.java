package com.Matrimony_Management_System_Backend.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.dtos.OtpVerificationDTO;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.repositories.AdminRepository;
import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.service.OtpVerifyService;

@Service
public class OtpVerificationerviceIMPL implements OtpVerifyService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public EmailResponse otpVerify(OtpVerificationDTO verificationDTO) {

        EmailResponse response = new EmailResponse();

        // Admin Check
        Admin admin = adminRepository.findByEmail(verificationDTO.getEmail())
                .orElse(null);

        if (admin != null) {

            if (admin.getOtp() != null &&
                    admin.getOtp().equals(verificationDTO.getOtp())) {

                admin.setOtpVerified(true);
                admin.setOtp(null);

                adminRepository.save(admin);

                response.setSuccess(true);
                response.setMessage("Admin OTP Verified Successfully");

                return response;
            }

            response.setSuccess(false);
            response.setMessage("Invalid OTP");

            return response;
        }

        // Customer Check
        Customer customer = customerRepository.findByEmail(verificationDTO.getEmail())
                .orElse(null);

        if (customer != null) {

            if (customer.getOtp() != null &&
                    customer.getOtp().equals(verificationDTO.getOtp())) {

                customer.setOtpVerified(true);
                customer.setOtp(null);

                customerRepository.save(customer);

                response.setSuccess(true);
                response.setMessage("Customer OTP Verified Successfully");

                return response;
            }

            response.setSuccess(false);
            response.setMessage("Invalid OTP");

        }
        return response;
    }
    
}