package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Consultancy;

public interface ConsultancyService {
	
	Consultancy saveConsultancy (Consultancy consultancy);
	
	List<Consultancy> getAllConsultancy();
	
	Consultancy getConsultancyById(int id);
	
	void deleteConsultancyById(int id);

}
