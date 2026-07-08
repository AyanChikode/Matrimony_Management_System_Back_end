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

import com.Matrimony_Management_System_Backend.dtos.ReligionDto;
import com.Matrimony_Management_System_Backend.entities.Religion;
import com.Matrimony_Management_System_Backend.service.ReligionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/religion")
@CrossOrigin
public class ReligionController {

	@Autowired
	private ReligionService religionService;
	
	@PostMapping("/register")
	public ResponseEntity<Religion> saveReligion (@Valid @RequestBody ReligionDto religionDto){
		
		Religion religion = new Religion();
		
		religion.setReligion_name(religionDto.getReligion_name());
		religion.setIsActive(religionDto.getIsActive());
		
		Religion saveReligion = religionService.saveReligion(religion);
		return new ResponseEntity<Religion>(saveReligion, HttpStatus.CREATED);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Religion>> getAllReligion(){
		
		List<Religion> religion = religionService.getAllReligion();
		
		if (religion == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(religion, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Religion> getReligionById(@PathVariable ("id") int id){
		
		Religion religion = religionService.getReligionById(id);
		
		if(religion == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(religion, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Religion> deleteReligionById(@PathVariable ("id") int id){
		
		Religion religion = religionService.getReligionById(id);
		
		if(religion == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		religionService.deleteReligionById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Religion> updateReligionById(@PathVariable ("id") int id,@Valid @RequestBody ReligionDto religionDto){
		
		Religion religion = religionService.getReligionById(id);
		
		if(religion == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		religion.setReligion_name(religionDto.getReligion_name());
		religion.setIsActive(religionDto.getIsActive());
		
		Religion saveReligion = religionService.saveReligion(religion);
		return new ResponseEntity<Religion>(saveReligion, HttpStatus.CREATED);
	}
	
	
}
