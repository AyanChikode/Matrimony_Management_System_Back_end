package com.Matrimony_Management_System_Backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.Village;

@Repository
public interface VillageRepository extends JpaRepository<Village, Integer> {

}
