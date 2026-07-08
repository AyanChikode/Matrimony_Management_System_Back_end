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

import com.Matrimony_Management_System_Backend.dtos.CasteDto;
import com.Matrimony_Management_System_Backend.entities.Caste;
import com.Matrimony_Management_System_Backend.entities.Religion;
import com.Matrimony_Management_System_Backend.service.CasteService;
import com.Matrimony_Management_System_Backend.service.ReligionService;
import com.Matrimony_Management_System_Backend.serviceimpl.CasteIMPL;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/castes")
@CrossOrigin
public class CasteController {

	@Autowired
	private CasteService casteService;
	
	@Autowired
	private ReligionService religionService;
	
	@PostMapping("/register")
	public ResponseEntity<Caste> saveCaste(@Valid @RequestBody CasteDto casteDto){
		
		Caste caste = new Caste();
		caste.setCaste_name(casteDto.getCaste_name());
		caste.setCreated_At(LocalDateTime.now());
		Religion religion = religionService.getReligionById(casteDto.getReligion_id());
		if(religion == null) {
			return new ResponseEntity<> (HttpStatus.NOT_FOUND);
		}
		caste.setReligion_id(religion);
		Caste saveCaste = casteService.saveCaste(caste);
		return new ResponseEntity<>( saveCaste, HttpStatus.OK);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Caste>> getAllCaste(){
		List<Caste> castes = casteService.getAllCaste();
		if(castes == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(castes, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	
	public ResponseEntity<Caste> getCasteById (@PathVariable ("id") int id){
		
		Caste caste = casteService.getCasteById(id);
		
		if(caste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(caste, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteCasteById(@PathVariable ("id") int id){
		
		Caste caste = casteService.getCasteById(id);
		
		if(caste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		casteService.deleteCasteById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Caste> updateCasteById(@PathVariable ("id") int id , @Valid @RequestBody CasteDto casteDto ){
		Caste caste = casteService.getCasteById(id);
		
		if(caste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		caste.setCaste_name(casteDto.getCaste_name());
		caste.setUpdated_At(LocalDateTime.now());
		Religion religion = religionService.getReligionById(casteDto.getReligion_id());
		if(religion == null) {
			return new ResponseEntity<> (HttpStatus.NOT_FOUND);
		}
		caste.setReligion_id(religion);
		Caste saveCaste = casteService.saveCaste(caste);
		return new ResponseEntity<>( saveCaste, HttpStatus.OK);
		
	}
}
