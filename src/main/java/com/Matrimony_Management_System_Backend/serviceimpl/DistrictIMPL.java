package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.District;
import com.Matrimony_Management_System_Backend.repositories.DistrictRepository;
import com.Matrimony_Management_System_Backend.service.DistrictService;

@Service
public class DistrictIMPL implements DistrictService {
	
	@Autowired
	private DistrictRepository districtRepository;

	@Override
	public District saveDistrict(District district) {
		// TODO Auto-generated method stub
		try {
			
		return districtRepository.save(district);
		} catch(Exception e) {
			throw new DatabaseException("District not save");
		}
	}

	@Override
	public List<District> getAllDistrict() {
		// TODO Auto-generated method stub
		try {
			
		return districtRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("District List Not found");
		}
	}

	@Override
	public District getDistrictById(int id) {
		// TODO Auto-generated method stub
		return districtRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("District is not available with this Id:" +id));
	}

	@Override
	public void deleteDistrictById(int id) {
		// TODO Auto-generated method stub
		try {		
		districtRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("District is not available with this Id:" +id);
		}
	}

}
