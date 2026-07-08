package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Plan;

public interface PlanService {
	
	Plan savePlan (Plan plan);
	
	List<Plan> getAllPlan();
	
	Plan getPlanById(int id);
	
	void deletePlanById(int id);

}
