package com.Matrimony_Management_System_Backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Matrimony_Management_System_Backend.entities.ProfileInterest;

public interface ProfileInterestRepository extends JpaRepository<ProfileInterest, Long> {

    // Sent Interests
    List<ProfileInterest> findByFromCustomer_Id(Integer customerId);

    // Received Interests
    List<ProfileInterest> findByToCustomer_Id(Integer customerId);

    // Duplicate Interest Check
    boolean existsByFromCustomer_IdAndToCustomer_Id(
            Integer fromCustomerId,
            Integer toCustomerId
    );

    // Accepted interests sent by customer
    List<ProfileInterest> findByStatusAndFromCustomer_Id(
            String status,
            Integer customerId
    );

    // Accepted interests received by customer
    List<ProfileInterest> findByStatusAndToCustomer_Id(
            String status,
            Integer customerId
    );

    long countByStatus(String status);

    @Query("""
            SELECT p
            FROM ProfileInterest p
            WHERE
            (
                p.fromCustomer.id = :customerId
                OR
                p.toCustomer.id = :customerId
            )
            AND p.status = 'ACCEPTED'
            """)
    List<ProfileInterest> findMutualMatches(Integer customerId);
    
    
}