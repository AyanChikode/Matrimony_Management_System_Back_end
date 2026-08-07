package com.Matrimony_Management_System_Backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Matrimony_Management_System_Backend.entities.CustomerProfile;

@Repository
public interface DashboardRepository extends JpaRepository<CustomerProfile,Integer>{

    // Male Female

    @Query("""
            SELECT gender,
            COUNT(gender)
            FROM CustomerProfile
            GROUP BY gender
            """)
    List<Object[]> genderCount();


    // Religion Wise

    @Query("""
            SELECT
            c.religion_id.religion_name,
            COUNT(c)
            FROM CustomerProfile c
            GROUP BY c.religion_id.religion_name
            """)
    List<Object[]> religionCount();


    // State Wise

    @Query("""
            SELECT
            c.state_id.name,
            COUNT(c)
            FROM CustomerProfile c
            GROUP BY c.state_id.name
            """)
    List<Object[]> stateCount();


    // Monthly Registration

    @Query("""
            SELECT
            MONTH(createdAt),
            COUNT(id)
            FROM CustomerProfile
            GROUP BY MONTH(createdAt)
            ORDER BY MONTH(createdAt)
            """)
    List<Object[]> registrationTrend();

} 


