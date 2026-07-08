package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Religion;
import com.Matrimony_Management_System_Backend.repositories.ReligionRepository;
import com.Matrimony_Management_System_Backend.service.ReligionService;

@Service
public class ReligionIMPL implements ReligionService {
	
	@Autowired
	private ReligionRepository religionRepository;

	@Override
	public Religion saveReligion(Religion religion) {
		// TODO Auto-generated method stub
		try {
			
		return religionRepository.save(religion);
		}
		catch(Exception e) {
			throw new DatabaseException("Religion Is Not Save");
		}
	}

	@Override
	public List<Religion> getAllReligion() {
		// TODO Auto-generated method stub
		try {
			
		return religionRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Religion List Not Available");
		}
	}

	@Override
	public Religion getReligionById(int id) {
		// TODO Auto-generated method stub
		return religionRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Religion not found with this id:"+id));
	}

	@Override
	public void deleteReligionById(int id) {
		// TODO Auto-generated method stub
		try {
			
		religionRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Religion not found with this id:"+id);
		}
	}

}
