package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.service.CustomerService;

@Service
public class CustomerIMPL implements CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Customer saveCustomer(Customer customer) {
		// TODO Auto-generated method stub
		try {
			
		return customerRepository.save(customer);
		}
		catch(Exception e) {
			throw new DatabaseException("Customer not saved");
		}
	}

	@Override
	public List<Customer> getAllCustomer() {
		// TODO Auto-generated method stub
		try {
			
		return customerRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Customer List Not Available...");
		}
	}

	@Override
	public Customer getCustomerById(int id) {
		// TODO Auto-generated method stub
		return customerRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer List are not exist with this Id:"+id));
	}

	@Override
	public void deleteCustomerById(int id) {
		// TODO Auto-generated method stub
		try {
			
		customerRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Customer not delete with this Id:"+id);
		}
	}
	
	@Override
    public String verifyOtp(String email, String otp) {

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Admin not found with email: " + email));

        if (customer.getEmail() != null &&
        		customer.getEmail().equals(otp)) {

        	customer.setEmail(email);
        	customer.setOtp(null);

            customerRepository.save(customer);

            return "OTP Verified Successfully";
        }

        return "Invalid OTP";
    }
	
	@Override
	public List<Customer> searchCustomer(String keyword) {

	    return customerRepository
	            .findByCustomerNameContainingIgnoreCase(keyword);

	}

	@Override
	public Customer blockCustomer(Integer id) {

	    Customer customer = getCustomerById(id);

	    customer.setIsBlocked(true);

	    return customerRepository.save(customer);

	}

	@Override
	public Customer unblockCustomer(Integer id) {

	    Customer customer = getCustomerById(id);

	    customer.setIsBlocked(false);

	    return customerRepository.save(customer);

	}
	
	public List<Customer> getActiveCustomers() {

	    return customerRepository.findByIsBlockedFalse();

	}

	@Override
	public List<Customer> getBlockedCustomers() {

	    return customerRepository.findByIsBlockedTrue();

	}

}
