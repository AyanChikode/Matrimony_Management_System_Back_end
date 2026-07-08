package com.Matrimony_Management_System_Backend.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.Response.JwtResponse;
import com.Matrimony_Management_System_Backend.Response.LoginResponce;
import com.Matrimony_Management_System_Backend.dtos.LoginRequest;
import com.Matrimony_Management_System_Backend.dtos.PasswordresetDto;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.Consultancy;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.repositories.AdminRepository;
import com.Matrimony_Management_System_Backend.repositories.ConsultancyRepository;
import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.security.JwtUtil;
import com.Matrimony_Management_System_Backend.service.AuthService;

@Service
public class AuthIMPL implements AuthService {

    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private ConsultancyRepository consultancyRepository;

    @Autowired 
    private PasswordEncoder passwordEncoder;
    @Autowired 
    private JwtUtil jwtUtil;

    @Override
    public JwtResponse CustomerLogin(LoginRequest loginRequest) {

        Customer customer = customerRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Email not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), customer.getPassword())) 
            throw new RuntimeException("Invalid Password");
            
        String role = customer.getRole().name();
        String token = jwtUtil.generateToken(customer.getEmail(), role);

        customer.setToken(token);
        customerRepository.save(customer);

        return new JwtResponse(token, role, customer);

    }

    @Override
    public JwtResponse AdminLogin(LoginRequest loginRequest) {

        Admin admin = adminRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Email not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), admin.getPassword())) 
            throw new RuntimeException("Invalid Password");
       
        String role = admin.getRole().name();
        String token = jwtUtil.generateToken(admin.getEmail(), role);

        admin.setToken(token);
        adminRepository.save(admin);

        return new JwtResponse(token, role, admin);   
    }

//	@Override
//	public JwtResponse ConsultancyLogin(LoginRequest loginRequest) {
//		// TODO Auto-generated method stub
//		Consultancy consultancy = consultancyRepository.findByEmail(loginRequest.getEmail())
//                .orElseThrow(() -> new ResourceNotFoundException("Email not found"));
//
//        if (!passwordEncoder.matches(loginRequest.getPassword(), consultancy.getPassword())) 
//            throw new RuntimeException("Invalid Password");
//            
//            String role = consultancy.getRole().name();
//            String token = jwtUtil.generateToken(consultancy.getEmail(), role);
//
//        
//             return new JwtResponse(token, role, consultancy);	
//             
//	}

	@Override
	public EmailResponse passwordReset(PasswordresetDto passwordresetDto) {
		
		 Admin admin = adminRepository.findByEmail(passwordresetDto.getEmail())
	                .orElseThrow(() -> new ResourceNotFoundException("Email not found"));
		 
		 if(!admin.isOtpVerified()) {
			 throw new ResourceNotFoundException("Otp Verify Plzzz....!");
		 }
		 
		 admin.setPassword(passwordEncoder.encode(passwordresetDto.getNewPassword()));
		 admin.setOtp(null);
		 admin.setOtpVerified(false);
		 
		 adminRepository.save(admin);
		 
		 EmailResponse emailResponse = new EmailResponse();
		 
		 emailResponse.setMessage("Password Updated...!");
		 emailResponse.setSuccess(true);
		 
		 return emailResponse;
		 
	}
}