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

import com.Matrimony_Management_System_Backend.dtos.AdminDto;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.Role;
import com.Matrimony_Management_System_Backend.security.PasswordEncoderConfig;
import com.Matrimony_Management_System_Backend.service.AdminService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {
  
	@Autowired
	private AdminService adminService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/register")
	public ResponseEntity<Admin> saveAdmin(@Valid @RequestBody AdminDto adminDto){
		
		Admin admin = new Admin();
		
		admin.setName(adminDto.getCustomerName());
		admin.setEmail(adminDto.getEmail());
		admin.setPassword(passwordEncoder.encode(adminDto.getPassword()));
		admin.setMobile_no(adminDto.getPhoneNo());
		admin.setIsActive(adminDto.getIsActive());
		admin.setRole(Role.ADMIN);
		admin.setToken(adminDto.getToken());
		admin.setCreated_At(LocalDateTime.now());
		admin.setUpdated_At(LocalDateTime.now());
		
		Admin saveAdmin = adminService.saveAdmin(admin);
		return new ResponseEntity<Admin>(saveAdmin, HttpStatus.CREATED);

	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Admin>>getAllAdmin(){
		
	List<Admin> admin = adminService.getAllAdmin();
	if(admin == null) {
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	return new ResponseEntity<>(admin, HttpStatus.OK);
	
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Admin>getAdminById(@PathVariable("id") int id){
		
		
		Admin admin = adminService.getAdminById(id);
		
		if(admin == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(admin, HttpStatus.OK);
	}
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Admin>DeleteAdminById(@PathVariable("id") int id){
		Admin admin = adminService.getAdminById(id);
		
		if( admin == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		adminService.deleteAdminById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Admin>UpdateAdminBtId(@PathVariable("id") int id, @Valid @RequestBody AdminDto adminDto){

		Admin admin = adminService.getAdminById(id);
		
		if(admin == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		admin.setName(adminDto.getCustomerName());
		admin.setEmail(adminDto.getEmail());
		admin.setPassword(passwordEncoder.encode(adminDto.getPassword()));
		admin.setMobile_no(adminDto.getPhoneNo());
		admin.setIsActive(adminDto.getIsActive());
		admin.setCreated_At(LocalDateTime.now());
		admin.setUpdated_At(LocalDateTime.now());
		
		Admin saveAdmin = adminService.saveAdmin(admin);
		return new ResponseEntity<Admin>(saveAdmin, HttpStatus.CREATED);

		
	}
	
}
