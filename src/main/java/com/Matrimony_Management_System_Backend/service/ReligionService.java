package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Religion;
import com.Matrimony_Management_System_Backend.entities.State;

public interface ReligionService {
	
	Religion saveReligion (Religion religion);
	
	List<Religion> getAllReligion();
	
	Religion getReligionById(int id);
	
	void deleteReligionById(int id);

}
