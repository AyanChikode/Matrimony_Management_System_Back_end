package com.Matrimony_Management_System_Backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import com.Matrimony_Management_System_Backend.entities.CustomerProfile;

@Repository
public interface CustomerProfilerepository extends JpaRepository<CustomerProfile, Integer> {

	 @Query("""
	           SELECT cp    
	           FROM CustomerProfile cp
	           WHERE cp.customer_id.id = :customerId
	           """)
	    Optional<CustomerProfile> findProfileByCustomerId(
	            @Param("customerId") Integer customerId);
}
