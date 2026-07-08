package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Admin;
import com.Matrimony_Management_System_Backend.entities.State;

public interface StateService {

	State saveState (State state);
	
	List<State> getAllState();
	
	State getStateById(int id);
	
	void deleteStateById(int id);
}
