package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Caste;

public interface CasteService {

	Caste saveCaste (Caste caste);
	
	List<Caste> getAllCaste();
	
	Caste getCasteById(int id);
	
	void deleteCasteById(int id);
	
	
}
