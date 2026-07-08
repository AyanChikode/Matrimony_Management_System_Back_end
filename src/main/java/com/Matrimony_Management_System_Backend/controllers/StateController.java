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

import com.Matrimony_Management_System_Backend.dtos.StateDto;
import com.Matrimony_Management_System_Backend.entities.State;
import com.Matrimony_Management_System_Backend.service.StateService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/states")
@CrossOrigin
public class StateController {

	@Autowired
	private StateService stateService;
	
	@PostMapping("/register")
	public ResponseEntity<State> saveState(@Valid @RequestBody StateDto stateDto){
		
		
		State state = new State();
		
		state.setName(stateDto.getName());

		
		State saveState = stateService.saveState(state);
		return new ResponseEntity<State>(saveState, HttpStatus.CREATED);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<State>> getAllState(){
		
		List<State> state = stateService.getAllState();
		
		if(state == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(state, HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<State> getStateById(@PathVariable("id") int id){
		
		State state = stateService.getStateById(id);
		
		if(state == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		return new ResponseEntity<>(state, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<State> deleteStateById(@PathVariable("id") int id){
		
		State state = stateService.getStateById(id);
		
		if(state == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		stateService.deleteStateById(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<State> updateStateById (@PathVariable("id") int id ,@Valid @RequestBody StateDto stateDto){
		
State state = stateService.getStateById(id);
		
		if(state == null) {
			
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
		state.setName(stateDto.getName());

		
		State saveState = stateService.saveState(state);
		return new ResponseEntity<State>(saveState, HttpStatus.CREATED);
	}
}
