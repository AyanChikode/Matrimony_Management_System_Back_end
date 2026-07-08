package com.Matrimony_Management_System_Backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.Consultancy;

@Repository
public interface ConsultancyRepository extends JpaRepository<Consultancy, Integer> {

	 Optional<Consultancy> findByEmail(String email);
}
