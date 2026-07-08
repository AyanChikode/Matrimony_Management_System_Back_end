package com.Matrimony_Management_System_Backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Integer> {

	 Optional<Admin> findByEmail(String email);
	 
	 boolean existsByEmail(String email);
	 
}
