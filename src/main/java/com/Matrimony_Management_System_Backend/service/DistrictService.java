package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.District;

public interface DistrictService {

	District saveDistrict (District district);
	
	List<District> getAllDistrict();
	
	District getDistrictById(int id);
	
	void deleteDistrictById(int id);
}
