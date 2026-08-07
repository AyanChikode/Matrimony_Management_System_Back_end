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

import com.Matrimony_Management_System_Backend.dtos.TalukaDto;
import com.Matrimony_Management_System_Backend.entities.District;
import com.Matrimony_Management_System_Backend.entities.Taluka;
import com.Matrimony_Management_System_Backend.service.DistrictService;
import com.Matrimony_Management_System_Backend.service.TalukaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/talukas")
@CrossOrigin
public class TalukaController {

	@Autowired
	private TalukaService talukaService;
	
	@Autowired
	private DistrictService districtService;
	
	@PostMapping("/register")
	public ResponseEntity<Taluka> saveTaluka(@Valid @RequestBody TalukaDto talukaDto){
		
		District district = districtService.getDistrictById(talukaDto.getDistrict_id());
		
		if(district == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		Taluka taluka = new Taluka();
		taluka.setName(talukaDto.getName());
		taluka.setDistrict_id(district);
		
		Taluka savedTaluka = talukaService.saveTaluka(taluka);
		return new ResponseEntity<>(savedTaluka, HttpStatus.OK);
		
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Taluka>> getAllTaluka(){
		
		List<Taluka> taluka = talukaService.getAllTaluka();
		
		if (taluka == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(taluka, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<Taluka> getTalukabyId(@PathVariable ("id") int id){
		
		Taluka taluka = talukaService.getTalukaById(id);
		
		if(taluka == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(taluka, HttpStatus.OK); 
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteTalukaById(@PathVariable ("id") int id){
		
		Taluka taluka = talukaService.getTalukaById(id);
		
		if(taluka == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		talukaService.deleteTalukaById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Taluka> updateTalukaById(@PathVariable ("id") int id,@Valid @RequestBody TalukaDto talukaDto ){
		
		Taluka taluka = talukaService.getTalukaById(id);
		
		if(taluka == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
District district = districtService.getDistrictById(talukaDto.getDistrict_id());
		
		if(district == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		taluka.setName(talukaDto.getName());
		taluka.setDistrict_id(district);
		
		Taluka savedTaluka = talukaService.saveTaluka(taluka);
		return new ResponseEntity<>(savedTaluka, HttpStatus.OK);
	}
}
