package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.CustomerPlan;

public interface CustomerPlanService {

	CustomerPlan saveCustomerPlan (CustomerPlan customerPlan);
	
	List<CustomerPlan> getAllCustomerPlan();
	
	CustomerPlan getCustomerPlanById(int id);
	
	void deleteCustomerPlanById(int id);
}
