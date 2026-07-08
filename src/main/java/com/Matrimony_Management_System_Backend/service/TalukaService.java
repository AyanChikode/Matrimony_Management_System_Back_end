package com.Matrimony_Management_System_Backend.service;

import java.util.List;
import com.Matrimony_Management_System_Backend.entities.Taluka;

public interface TalukaService {
	
	Taluka saveTaluka (Taluka taluka);
	
	List<Taluka> getAllTaluka();
	
	Taluka getTalukaById(int id);
	
	void deleteTalukaById(int id);

}
