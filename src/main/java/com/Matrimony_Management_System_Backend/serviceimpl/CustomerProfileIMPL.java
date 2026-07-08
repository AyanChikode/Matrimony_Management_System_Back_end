package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.entities.CustomerProfile;
import com.Matrimony_Management_System_Backend.repositories.CustomerProfilerepository;
import com.Matrimony_Management_System_Backend.service.CustomerProfileService;

@Service
public class CustomerProfileIMPL implements CustomerProfileService{
	
	@Autowired
	private CustomerProfilerepository customerProfilerepository;

	@Override
	public CustomerProfile saveCustomerProfile(CustomerProfile customerProfile) {
		// TODO Auto-generated method stub
		return customerProfilerepository.save(customerProfile);
	}

	@Override
	public List<CustomerProfile> getAllCustomerProfile() {
		// TODO Auto-generated method stub
		return customerProfilerepository.findAll();
	}

	@Override
	public CustomerProfile getCustomerProfileById(int id) {
		// TODO Auto-generated method stub
		return customerProfilerepository.findById(id).orElse(null);
	}

	@Override
	public void deleteCustomerProfileById(int id) {
		// TODO Auto-generated method stub
		customerProfilerepository.deleteById(id);
	}

}
