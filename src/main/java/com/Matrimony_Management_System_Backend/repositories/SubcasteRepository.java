package com.Matrimony_Management_System_Backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.Subcaste;

@Repository
public interface SubcasteRepository extends JpaRepository<Subcaste, Integer> {

}
