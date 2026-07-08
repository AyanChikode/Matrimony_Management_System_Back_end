package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Village;
import com.Matrimony_Management_System_Backend.repositories.VillageRepository;
import com.Matrimony_Management_System_Backend.service.VillageService;


@Service
public class VillageIMPL implements VillageService {

	@Autowired
	private VillageRepository villageRepository;
	
	@Override
	public Village saveVillage(Village village) {
		// TODO Auto-generated method stub
		try {
			
		return villageRepository.save(village);
		}
		catch(Exception e) {
			throw new DatabaseException("Village not save...");
		}
	}

	@Override
	public List<Village> getAllVillage() {
		// TODO Auto-generated method stub
		try {
			
		return villageRepository.findAll();
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Village List Not Available");
		}
	}

	@Override
	public Village getVillageById(int id) {
		// TODO Auto-generated method stub
		return villageRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Village not available with this id:"+id));
	}

	@Override
	public void deleteVillageById(int id) {
		// TODO Auto-generated method stub
		try {
			
		villageRepository.deleteById(id);
		}
		catch(Exception e) {
			throw new ResourceNotFoundException("Village not available with this id:"+id);
		}
	}

}
