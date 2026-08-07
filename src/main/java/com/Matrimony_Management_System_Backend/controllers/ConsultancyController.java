package com.Matrimony_Management_System_Backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Matrimony_Management_System_Backend.dtos.ConsultancyDto;
import com.Matrimony_Management_System_Backend.entities.Consultancy;
import com.Matrimony_Management_System_Backend.entities.Role;
import com.Matrimony_Management_System_Backend.repositories.ConsultancyRepository;
import com.Matrimony_Management_System_Backend.service.ConsultancyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/consultancies")
@CrossOrigin
public class ConsultancyController {

	@Autowired
	private ConsultancyService consultancyService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/register")
	public ResponseEntity<Consultancy> saveConsultancy(@Valid @RequestBody ConsultancyDto consultancyDTO) {
	       
        Consultancy consultancy = new Consultancy();
        
        consultancy.setName(consultancyDTO.getName());
        consultancy.setConsultancy_key(consultancyDTO.getConsultancy_key());
        consultancy.setCreated_by(consultancyDTO.getCreated_by());
        consultancy.setEmail(consultancyDTO.getEmail());
        consultancy.setPhoneNo(consultancyDTO.getPhoneNo());
        consultancy.setAddress(consultancyDTO.getAddress());
        consultancy.setPassword(passwordEncoder.encode(consultancyDTO.getPassword()));
        consultancy.setCreated_At(LocalDateTime.now());
        consultancy.setUpdated_At(LocalDateTime.now());
        consultancy.setRole(Role.CONSULTANCY);

        
        Consultancy saved = consultancyService.saveConsultancy(consultancy);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }
	
	 @GetMapping("/list")
	    public ResponseEntity<List<Consultancy>> getAllConsultancies() {
	        List<Consultancy> consultancy = consultancyService.getAllConsultancy();
	        if (consultancy == null) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }
	        return new ResponseEntity<>(consultancy, HttpStatus.OK);
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Consultancy> getConsultancyById(@PathVariable("id") int id) {
	       
	    	Consultancy consultancy = consultancyService.getConsultancyById(id);
	        if (consultancy == null) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }
	        return new ResponseEntity<>(consultancy, HttpStatus.OK);
	    }
	    
	    @DeleteMapping("delete/{id}")
	    public ResponseEntity<Void> deleteConsultancyById(@PathVariable("id") int id){
	    	
	    	Consultancy consultancy = consultancyService.getConsultancyById(id);
	        if (consultancy == null) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }

	    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	    }
	    
	    @PutMapping("/update/{id}")
	    ResponseEntity<Consultancy>updateConsultancyById(@PathVariable("id") int id, @Valid @RequestBody ConsultancyDto consultancyDTO){
	    	
	    	Consultancy consultancy = consultancyService.getConsultancyById(id);
	        if (consultancy == null) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }
	        
	        consultancy.setName(consultancyDTO.getName());
	        consultancy.setConsultancy_key(consultancyDTO.getConsultancy_key());
	        consultancy.setCreated_by(consultancyDTO.getCreated_by());
	        consultancy.setEmail(consultancyDTO.getEmail());
	        consultancy.setPhoneNo(consultancyDTO.getPhoneNo());
	        consultancy.setAddress(consultancyDTO.getAddress());
	        consultancy.setPassword(passwordEncoder.encode(consultancyDTO.getPassword()));
	        consultancy.setCreated_At(LocalDateTime.now());
	        consultancy.setUpdated_At(LocalDateTime.now());
	        
	        Consultancy saved = consultancyService.saveConsultancy(consultancy);
	        return new ResponseEntity<>(saved, HttpStatus.OK);
	    }
}

