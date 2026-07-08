package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Subcaste;

public interface SubcasteService {
	
	Subcaste saveSubcaste (Subcaste subcaste);
	
	List<Subcaste> getAllSubcaste();
	
	Subcaste getSubcasteById(int id);
	
	void deleteSubcasteById(int id);

}
