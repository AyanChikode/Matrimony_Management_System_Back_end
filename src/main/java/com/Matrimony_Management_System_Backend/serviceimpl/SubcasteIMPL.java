package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Subcaste;
import com.Matrimony_Management_System_Backend.repositories.SubcasteRepository;
import com.Matrimony_Management_System_Backend.service.SubcasteService;

@Service
public class SubcasteIMPL implements SubcasteService {

	
	@Autowired
	private SubcasteRepository subcasteRepository;
	@Override
	public Subcaste saveSubcaste(Subcaste subcaste) {
		// TODO Auto-generated method stub
		try {
			
		return subcasteRepository.save(subcaste);
		}
		catch(Exception e) {
			throw new DatabaseException("Subcaste IS not save ... ");
		}
	}

	@Override
	public List<Subcaste> getAllSubcaste() {
		// TODO Auto-generated method stub
		try {
			
		return subcasteRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Subcaste List Is Not Available...");
		}
	}

	@Override
	public Subcaste getSubcasteById(int id) {
		// TODO Auto-generated method stub
		return subcasteRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Subcaste is not available with this Id:"+id));
	}

	@Override
	public void deleteSubcasteById(int id) {
		// TODO Auto-generated method stub
		try {
			
		subcasteRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Subcatse Is Not Available With this Id:"+id);
		}
	}

}
