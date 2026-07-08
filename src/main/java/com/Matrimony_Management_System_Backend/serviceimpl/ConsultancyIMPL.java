package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Consultancy;
import com.Matrimony_Management_System_Backend.repositories.ConsultancyRepository;
import com.Matrimony_Management_System_Backend.service.ConsultancyService;

@Service
public class ConsultancyIMPL implements ConsultancyService {
	
	@Autowired
	private ConsultancyRepository consultancyRepository;

	@Override
	public Consultancy saveConsultancy(Consultancy consultancy) {
		// TODO Auto-generated method stub
		try {
			
		return consultancyRepository.save(consultancy);
		}
		catch(Exception e) {
//			 e.printStackTrace();
			throw new RuntimeException("consultancy not save...");
		}
	}

	@Override
	public List<Consultancy> getAllConsultancy() {
		// TODO Auto-generated method stub
		try {
			
		return consultancyRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("consultancy List not available");
		}
	}

	@Override
	public Consultancy getConsultancyById(int id) {
		// TODO Auto-generated method stub
		return consultancyRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("consultancy not exits with this Id:" +id));
	}

	@Override
	public void deleteConsultancyById(int id) {
		// TODO Auto-generated method stub
		try {
			
		consultancyRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("consultancy is not exits of this id...");
		}
	}

}
