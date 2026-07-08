package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Plan;
import com.Matrimony_Management_System_Backend.repositories.PlanRepository;
import com.Matrimony_Management_System_Backend.service.PlanService;

@Service
public class PlanIMPL implements PlanService {

	@Autowired
	private PlanRepository planRepository;
	@Override
	public Plan savePlan(Plan plan) {
		// TODO Auto-generated method stub
		try {
			
		return planRepository.save(plan);
		}
		catch(Exception e) {
			throw new DatabaseException("Plan Not Save...");
		}
	}

	@Override
	public List<Plan> getAllPlan() {
		// TODO Auto-generated method stub
		try {
			
		return planRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Plan List Is not available..."); 
		}
	}

	@Override
	public Plan getPlanById(int id) {
		// TODO Auto-generated method stub
		return planRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Plan Is not available with this Id:"+id));
	}

	@Override
	public void deletePlanById(int id) {
		// TODO Auto-generated method stub
		try {
			
		planRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("\"Plan Is not available with this Id:"+id);
		}
	}

}
