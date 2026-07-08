package com.Matrimony_Management_System_Backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.CustomerPlan;

@Repository
public interface CustomerPlanRepository extends JpaRepository<CustomerPlan, Integer> {

}
