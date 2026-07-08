package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.CustomerProfile;


public interface CustomerProfileService {

	CustomerProfile saveCustomerProfile (CustomerProfile customerProfile);
	
	List<CustomerProfile> getAllCustomerProfile();
	
	CustomerProfile getCustomerProfileById(int id);
	
	void deleteCustomerProfileById(int id);

}
