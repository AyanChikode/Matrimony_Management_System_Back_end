package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.State;
import com.Matrimony_Management_System_Backend.repositories.StateRepository;
import com.Matrimony_Management_System_Backend.service.StateService;

@Service
public class StateIMPL implements StateService {
	
	@Autowired
	private StateRepository stateRepository;

	@Override
	public State saveState(State state) {
		// TODO Auto-generated method stub
		try {
			
		return stateRepository.save(state);
		}
		catch(Exception e) {
			throw new DatabaseException("State not save...");
		}
	}

	@Override
	public List<State> getAllState() {
		// TODO Auto-generated method stub
		try {
			
		return stateRepository.findAll();
		} 
		catch(Exception e) {
			throw new ResourceNotFoundException("State List Is Not Available..");
		}
	}

	@Override
	public State getStateById(int id) {
		// TODO Auto-generated method stub
		return stateRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("State Not Found With this Id:" +id));
	}

	@Override
	public void deleteStateById(int id) {
		// TODO Auto-generated method stub
		try {
			
		stateRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("State Not Found With this Id:" +id);
		}
	}

}
