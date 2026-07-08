package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Customer;

public interface CustomerService {
	
	Customer saveCustomer (Customer customer);
	
	List<Customer> getAllCustomer();
	
	Customer getCustomerById(int id);
	
	void deleteCustomerById(int id);
	
	String verifyOtp(String email, String otp);

	List<Customer> searchCustomer(String keyword);

	Customer blockCustomer(Integer id);

	Customer unblockCustomer(Integer id);
	
	List<Customer> getActiveCustomers();

	List<Customer> getBlockedCustomers();

}
