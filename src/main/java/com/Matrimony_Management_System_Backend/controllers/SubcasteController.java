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

import com.Matrimony_Management_System_Backend.dtos.SubcasteDto;
import com.Matrimony_Management_System_Backend.entities.Caste;
import com.Matrimony_Management_System_Backend.entities.Subcaste;
import com.Matrimony_Management_System_Backend.service.CasteService;
import com.Matrimony_Management_System_Backend.service.SubcasteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/subcastes")
@CrossOrigin
public class SubcasteController {
	
	@Autowired
	private SubcasteService subcasteService;
	
	@Autowired
	private CasteService casteService;
	
	@PostMapping("/register")
	public ResponseEntity<Subcaste> saveSubcaste(@Valid @RequestBody SubcasteDto subcasteDto){
		
		Caste caste = casteService.getCasteById(subcasteDto.getCaste_id());
		
		if(caste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		Subcaste subcaste = new Subcaste();
		subcaste.setSubcaste_Name(subcasteDto.getSubcaste_Name());
		subcaste.setCreated_At(LocalDateTime.now());
		subcaste.setCaste_id(caste);
		
		Subcaste savedsubcaste = subcasteService.saveSubcaste(subcaste);
		return new ResponseEntity<>(savedsubcaste, HttpStatus.OK);
		
		
	}
	
	
	@GetMapping("/list")
	public ResponseEntity<List<Subcaste>> getAllSubcaste(){
		
		List<Subcaste> subcaste = subcasteService.getAllSubcaste();
		
		if( subcaste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(subcaste, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Subcaste> getSubcasteById(@PathVariable ("id") int id){
	
		Subcaste subcaste = subcasteService.getSubcasteById(id);
		if(subcaste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(subcaste, HttpStatus.OK);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteSubcasteById(@PathVariable ("id") int id){
		
		Subcaste subcaste = subcasteService.getSubcasteById(id);
		if(subcaste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		subcasteService.deleteSubcasteById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Subcaste> updateSubcasteById(@PathVariable ("id") int id ,@Valid @RequestBody SubcasteDto subcasteDto){
		
		Subcaste subcaste = subcasteService.getSubcasteById(id);
		if(subcaste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		Caste caste = casteService.getCasteById(subcasteDto.getCaste_id());
		
		if(caste == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		
		subcaste.setSubcaste_Name(subcasteDto.getSubcaste_Name());
		subcaste.setCaste_id(caste);
		subcaste.setUpdatedAt(LocalDateTime.now());
		
		Subcaste savedsubcaste = subcasteService.saveSubcaste(subcaste);
		return new ResponseEntity<>(savedsubcaste, HttpStatus.OK);
		
	}

}
