package com.Matrimony_Management_System_Backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.State;

@Repository
public interface StateRepository extends JpaRepository<State, Integer> {

}
