package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.CustomerPlan;
import com.Matrimony_Management_System_Backend.repositories.CustomerPlanRepository;
import com.Matrimony_Management_System_Backend.service.CustomerPlanService;

@Service
public class CustomerPlanIMPL implements CustomerPlanService {

	@Autowired
	private CustomerPlanRepository customerPlanRepository;
	@Override
	public CustomerPlan saveCustomerPlan(CustomerPlan customerPlan) {
		// TODO Auto-generated method stub
		try {
			
		return customerPlanRepository.save(customerPlan);
		}
		catch(Exception e) {
			throw new DatabaseException("Plan not save");
		}
	}

	@Override
	public List<CustomerPlan> getAllCustomerPlan() {
		// TODO Auto-generated method stub
		try {
			
		return customerPlanRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Customer List not available...");
		}
	}

	@Override
	public CustomerPlan getCustomerPlanById(int id) {
		// TODO Auto-generated method stub
		return customerPlanRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer plan not exits with this Id:" +id));
	}

	@Override
	public void deleteCustomerPlanById(int id) {
		// TODO Auto-generated method stub
		try {
			
		customerPlanRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Customer plan not exits with this Id:" +id);
		}
	}

}
