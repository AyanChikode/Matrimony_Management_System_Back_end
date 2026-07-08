package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Village;

public interface VillageService {

	Village saveVillage (Village village);
	
	List<Village> getAllVillage();
	
	Village getVillageById(int id);
	
	void deleteVillageById(int id);
}
