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

import com.Matrimony_Management_System_Backend.dtos.VillageDto;
import com.Matrimony_Management_System_Backend.entities.Taluka;
import com.Matrimony_Management_System_Backend.entities.Village;
import com.Matrimony_Management_System_Backend.service.TalukaService;
import com.Matrimony_Management_System_Backend.service.VillageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/villages")
@CrossOrigin
public class VillageController {
	
	
	@Autowired
	private VillageService villageService;
	
	@Autowired
	private TalukaService talukaService;
	
	@PostMapping("/register")
	public ResponseEntity<Village> saveVillage(@Valid @RequestBody VillageDto villageDto){
		
		Taluka taluka = talukaService.getTalukaById(villageDto.getTaluka_id());
		
		if(taluka == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		Village village = new Village();
		
		village.setName(villageDto.getName());
		village.setCreatedAt(LocalDateTime.now());
		village.setTaluka_id(taluka);
		
		Village savedVillage = villageService.saveVillage(village);
		return new ResponseEntity<>(savedVillage, HttpStatus.OK);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Village>> getAllVillage(){
		
	
	List<Village> village = villageService.getAllVillage();
	
	if(village == null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
	}
	return new ResponseEntity<>(village, HttpStatus.OK);

	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Village> getVillageById(@PathVariable ("id") int id){
		
		Village village = villageService.getVillageById(id);
		
		if(village == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(village, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteVillageById(@PathVariable ("id") int id){
		
		Village village = villageService.getVillageById(id);
		
		if(village == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		villageService.deleteVillageById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Village> updateVillageById (@PathVariable ("id") int id,@Valid @RequestBody VillageDto villageDto){
		
		Village village = villageService.getVillageById(id);
		
		if(village == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		Taluka taluka = talukaService.getTalukaById(villageDto.getTaluka_id());
		
		if(taluka == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		village.setName(villageDto.getName());
		village.setTaluka_id(taluka);
		village.setUpdatedAt(LocalDateTime.now());
		Village savedVillage = villageService.saveVillage(village);
		return new ResponseEntity<>(savedVillage, HttpStatus.OK);
		
	}
}
