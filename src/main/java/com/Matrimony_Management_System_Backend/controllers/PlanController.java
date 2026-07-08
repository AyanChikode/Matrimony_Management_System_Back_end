package com.Matrimony_Management_System_Backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Matrimony_Management_System_Backend.dtos.PlanDto;
import com.Matrimony_Management_System_Backend.entities.Plan;
import com.Matrimony_Management_System_Backend.service.PlanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/plans")
@CrossOrigin
public class PlanController {
	
	@Autowired
	private PlanService planService;
	
	@PostMapping("/register")
	public ResponseEntity<Plan> savePlan (@Valid @RequestBody PlanDto planDto){
		
		Plan plan = new Plan();
		
		plan.setPlan_name(planDto.getPlan_name());
		plan.setPrice(planDto.getPrice());
		plan.setDuration_days(planDto.getDuration_days());
		plan.setIsActive(planDto.getIsActive());
		plan.setDescription(planDto.getDescription());
		plan.setCreated_At(LocalDateTime.now());
		plan.setUpdated_At(LocalDateTime.now());
		
		Plan savePlan = planService.savePlan(plan);
		return new ResponseEntity<Plan>(savePlan, HttpStatus.CREATED);
	}

	
	@GetMapping("/list")
	public ResponseEntity<List<Plan>> getAllPlan(){
	
	List<Plan> plan = planService.getAllPlan();
	
	if(plan == null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	return new ResponseEntity<>(plan, HttpStatus.OK);
	
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Plan> getPlanById (@PathVariable ("id") int id){
		
		Plan plan = planService.getPlanById(id);
		
		if(plan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(plan , HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Plan> deletePlanById (@PathVariable ("id") int id){
		
		Plan plan = planService.getPlanById(id);
		
		if(plan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		planService.deletePlanById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Plan> updatePlanById (@PathVariable ("id") int id , @Valid @RequestBody PlanDto planDto){

	Plan plan = planService.getPlanById(id);
	
	if(plan == null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	plan.setPlan_name(planDto.getPlan_name());
	plan.setPrice(planDto.getPrice());
	plan.setDuration_days(planDto.getDuration_days());
	plan.setDescription(planDto.getDescription());
	plan.setCreated_At(LocalDateTime.now());
	plan.setUpdated_At(LocalDateTime.now());
	
	Plan savePlan = planService.savePlan(plan);
	return new ResponseEntity<Plan>(savePlan, HttpStatus.CREATED);
	
}
}
