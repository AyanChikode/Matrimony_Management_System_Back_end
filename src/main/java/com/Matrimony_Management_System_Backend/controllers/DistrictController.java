package com.Matrimony_Management_System_Backend.controllers;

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

import com.Matrimony_Management_System_Backend.dtos.DistrictDto;
import com.Matrimony_Management_System_Backend.entities.District;
import com.Matrimony_Management_System_Backend.entities.State;
import com.Matrimony_Management_System_Backend.service.DistrictService;
import com.Matrimony_Management_System_Backend.service.StateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/districts")
@CrossOrigin
public class DistrictController {
	
	@Autowired
	private DistrictService districtService;
	
	@Autowired
	private StateService stateService;
	
	@PostMapping("/register")
	public ResponseEntity<District> saveDistrict(@Valid @RequestBody DistrictDto districtDto){
		
		State state = stateService.getStateById(districtDto.getState_id());
		
		if(state == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		District district = new District();
		district.setName(districtDto.getName());
		district.setState_id(state);
		
		District savedDistrict = districtService.saveDistrict(district);
		return new ResponseEntity<>(savedDistrict,HttpStatus.OK);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<District>> getAllDistrict(){
		
		List<District> district = districtService.getAllDistrict();
		
		if(district == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(district, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<District> getDistrictById(@PathVariable ("id") int id){
		
		District district = districtService.getDistrictById(id);
		if(district == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(district,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteDistrictById(@PathVariable ("id") int id){
		
		District district = districtService.getDistrictById(id);
		if(district == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		districtService.deleteDistrictById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<District> updateDistrictById(@PathVariable ("id") int id,@Valid @RequestBody DistrictDto districtDto){
		
		District district = districtService.getDistrictById(id);
		if(district == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		State state = stateService.getStateById(districtDto.getState_id());
		
		if(state == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		district.setName(districtDto.getName());
		district.setState_id(state);
		
		District savedDistrict = districtService.saveDistrict(district);
		return new ResponseEntity<>(savedDistrict,HttpStatus.OK);
	}

}
