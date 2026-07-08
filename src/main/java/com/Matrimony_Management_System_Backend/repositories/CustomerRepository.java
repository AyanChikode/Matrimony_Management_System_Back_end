package com.Matrimony_Management_System_Backend.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

	  Optional<Customer> findByEmail(String email);
	  
	  boolean existsByEmail(String email);
	  
	// Search Customer
	    List<Customer> findByCustomerNameContainingIgnoreCase(String customerName);

	    // Active Customers
	    List<Customer> findByIsBlockedFalse();

	    // Blocked Customers
	    List<Customer> findByIsBlockedTrue();
	    
	    

}
