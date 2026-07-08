package com.Matrimony_Management_System_Backend.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.dtos.EmailRequestDTO;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.repositories.AdminRepository;
import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.service.EmailSendService;
import com.Matrimony_Management_System_Backend.service.OtpGenerater;

@Service
public class EmailServiceIMPL implements EmailSendService {
	
	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private JavaMailSender mailSender;
	
	@Autowired
	private OtpGenerater otpGenerater;

	@Override
	public EmailResponse adminmail(EmailRequestDTO emailsenddto) {
		
		Admin admin = adminRepository.findByEmail(emailsenddto.getEmail()).orElseThrow(()-> new ResourceNotFoundException("Email is Invalid"));
		
		Long Otp = otpGenerater.generateOTP();
		admin.setOtp(Otp);
		adminRepository.save(admin);
		
		EmailResponse responce = new EmailResponse();
		try {
			
			SimpleMailMessage mail = new SimpleMailMessage();
			
			mail.setTo(emailsenddto.getEmail());
			mail.setSubject("Hi");
			mail.setText("Your OTP is"+Otp);
			
			mailSender.send(mail);
			
			responce.setMessage("Email send Successfully ");
			responce.setSuccess(true);
		} catch (Exception e) {
			responce.setSuccess(false);
			responce.setMessage("Failed to sent Email");
			
		}
		return responce;
	}

	@Override
	public EmailResponse customermail(EmailRequestDTO emailsenddto) {
		// TODO Auto-generated method stub
		Customer customer = customerRepository.findByEmail(emailsenddto.getEmail()).orElseThrow(()-> new ResourceNotFoundException("Email is Invalid"));
		
		Long Otp = otpGenerater.generateOTP();
		customer.setOtp(Otp);
		customerRepository.save(customer);
		
		EmailResponse responce = new EmailResponse();
		try {
			
			SimpleMailMessage mail = new SimpleMailMessage();
			
			mail.setTo(emailsenddto.getEmail());
			mail.setSubject("Hi");
			mail.setText("Your OTP is"+Otp);
			
			mailSender.send(mail);
			
			responce.setMessage("Email send Successfully ");
			responce.setSuccess(true);
		} catch (Exception e) {
			responce.setSuccess(false);
			responce.setMessage("Failed to sent Email");
		}
		return responce;
	}

//	@Override
//	public EmailResponse cumail(EmailRequestDTO emailRequestDTO) {
//		// TODO Auto-generated method stub
//		return null;
//	}


}
