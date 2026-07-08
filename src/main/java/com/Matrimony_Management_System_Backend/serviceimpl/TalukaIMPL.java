package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Taluka;
import com.Matrimony_Management_System_Backend.repositories.TalukaRepository;
import com.Matrimony_Management_System_Backend.service.TalukaService;

@Service
public class TalukaIMPL implements TalukaService {

	@Autowired
	private TalukaRepository talukaRepository;
	
	
	@Override
	public Taluka saveTaluka(Taluka taluka) {
		// TODO Auto-generated method stub
		try {
			
		return talukaRepository.save(taluka);
		}
		catch(Exception e) {
			throw new DatabaseException("Taluka is Not Save");
		}
	}

	@Override
	public List<Taluka> getAllTaluka() {
		// TODO Auto-generated method stub
		try {
			
		return talukaRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Taluka List Is Not Available");
		}
	}

	@Override
	public Taluka getTalukaById(int id) {
		// TODO Auto-generated method stub
		return talukaRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Taluka not Available with this Id:"+id));
	}

	@Override
	public void deleteTalukaById(int id) {
		// TODO Auto-generated method stub
		try {
			
		talukaRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Taluka not Available with this Id:"+id);
		}
	}

}
