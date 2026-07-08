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
import com.Matrimony_Management_System_Backend.dtos.CustomerPlanDto;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.entities.CustomerPlan;
import com.Matrimony_Management_System_Backend.entities.Plan;
import com.Matrimony_Management_System_Backend.service.CustomerPlanService;
import com.Matrimony_Management_System_Backend.service.CustomerService;
import com.Matrimony_Management_System_Backend.service.PlanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customerplans")
@CrossOrigin
public class CustomerPlanController {
	
	@Autowired
	private CustomerPlanService customerPlanService;
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private PlanService planService;
	
	@PostMapping("/register")
	public ResponseEntity<CustomerPlan> saveCustomerPlan(@Valid @RequestBody CustomerPlanDto customerPlanDto){
		
		Customer customer = customerService.getCustomerById(customerPlanDto.getCustomer_id());
		Plan plan = planService.getPlanById(customerPlanDto.getPlan_id());
		
		if(customer == null || plan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		CustomerPlan customerPlan = new CustomerPlan();
		customerPlan.setCustomer_id(customer);
        customerPlan.setPlan_id(plan);
        customerPlan.setStart_date(customerPlanDto.getStart_date());
        customerPlan.setExpiry_date(customerPlanDto.getExpiry_date());
        customerPlan.setCreatedAt(LocalDateTime.now());
        customerPlan.setUpdatedAt(LocalDateTime.now());
        
        CustomerPlan savedCustomerPlan = customerPlanService.saveCustomerPlan(customerPlan);
        return new ResponseEntity<>(savedCustomerPlan, HttpStatus.OK);
		
	}

	@GetMapping("/list")
	public ResponseEntity<List<CustomerPlan>> getAllCustomerPlan(){
		List<CustomerPlan> customerPlan = customerPlanService.getAllCustomerPlan();
		if(customerPlan == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(customerPlan , HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CustomerPlan> getCustomerPlanById(@PathVariable ("id") int id){
		CustomerPlan customerPlan = customerPlanService.getCustomerPlanById(id);
		
		if(customerPlan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteCustomerPlanById(@PathVariable ("id") int id){
		CustomerPlan customerPlan = customerPlanService.getCustomerPlanById(id);
		
		if(customerPlan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		customerPlanService.deleteCustomerPlanById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CustomerPlan> updateCustomerPlaanById(@PathVariable ("id") int id, @Valid @RequestBody CustomerPlanDto customerPlanDto){
		
		CustomerPlan customerPlan = customerPlanService.getCustomerPlanById(id);
		
		if(customerPlan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		Customer customer = customerService.getCustomerById(customerPlanDto.getCustomer_id());
		Plan plan = planService.getPlanById(customerPlanDto.getPlan_id());
		
		if(customer == null || plan == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		customerPlan.setCustomer_id(customer);
        customerPlan.setPlan_id(plan);
        customerPlan.setStart_date(customerPlanDto.getStart_date());
        customerPlan.setExpiry_date(customerPlanDto.getExpiry_date());
        customerPlan.setCreatedAt(LocalDateTime.now());
        customerPlan.setUpdatedAt(LocalDateTime.now());
        
        CustomerPlan savedCustomerPlan = customerPlanService.saveCustomerPlan(customerPlan);
        return new ResponseEntity<>(savedCustomerPlan, HttpStatus.OK);
	}
}
