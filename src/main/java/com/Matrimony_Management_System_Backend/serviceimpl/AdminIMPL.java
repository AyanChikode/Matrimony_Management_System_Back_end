package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.repositories.AdminRepository;
import com.Matrimony_Management_System_Backend.service.AdminService;

@Service
public class AdminIMPL implements AdminService {

	@Autowired
	private AdminRepository adminRepository;
	
	
	@Override
	public Admin saveAdmin(Admin admin) {
		
		try {
			
			return adminRepository.save(admin);
		
		}
		
		catch( Exception e){
			
			throw new DatabaseException("Failed to save admin due to database error");
			
		}
	}

	@Override
	public List<Admin> getAllAdmin() {

		try {
			
		return adminRepository.findAll();
		}
		catch(Exception e) {
			
			throw new DatabaseException("failed to find admin due database error");
		}
	}

	@Override
	public Admin getAdminById(int id) {
		
		return adminRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Admin not found with Id: " +id));
	}

	@Override
	public void deleteAdminById(int id) {
		
		try {
			
		adminRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Failed to delete admin due to database error");
		}
	}
	
	 @Override
	    public String verifyOtp(String email, String otp) {

	        Admin admin = adminRepository.findByEmail(email)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException("Admin not found with email: " + email));

	        if (admin.getEmail() != null &&
	                admin.getEmail().equals(otp)) {

	            admin.setEmail(email);
	            admin.setOtp(null);

	            adminRepository.save(admin);

	            return "OTP Verified Successfully";
	        }

	        return "Invalid OTP";
	    }

}
