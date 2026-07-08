package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Admin;

public interface AdminService {

	Admin saveAdmin (Admin admin);
	
	List<Admin> getAllAdmin();
	
	Admin getAdminById(int id);
	
	void deleteAdminById(int id);
	
	String verifyOtp(String email, String otp);


	
}
