package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Caste;
import com.Matrimony_Management_System_Backend.repositories.CasteRepository;
import com.Matrimony_Management_System_Backend.service.CasteService;

@Service
public class CasteIMPL implements CasteService {
	
	@Autowired
	private CasteRepository casteRepository;

	@Override
	public Caste saveCaste(Caste caste) {
		// TODO Auto-generated method stub
		
		try {
			
		return casteRepository.save(caste);
		}
		catch(Exception e) {
			throw new DatabaseException("Caste Can't save ...");
		}
	}

	@Override
	public List<Caste> getAllCaste() {
		// TODO Auto-generated method stub
		try {
			
		return casteRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Caste List Can't find");
		}
	}

	@Override
	public Caste getCasteById(int id) {
		// TODO Auto-generated method stub
		return casteRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Caste not find by id"+id));
	}

	@Override
	public void deleteCasteById(int id) {
		// TODO Auto-generated method stub
		try {
			
		casteRepository.deleteById(id);
		}
		catch (Exception e) {
			throw new ResourceNotFoundException("Caste can't delete By Id...");
		}
	}

}
