package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.repositories.DashboardRepository;
import com.Matrimony_Management_System_Backend.repositories.ProfileInterestRepository;
import com.Matrimony_Management_System_Backend.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService{

    @Autowired
    DashboardRepository dashboardRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    ProfileInterestRepository profileInterestRepository;

    @Override
    public Map<String, Object> dashboard() {

        Map<String,Object> map=new HashMap<>();

        map.put("totalCustomers",
                customerRepository.count());

        map.put("totalProfiles",
                dashboardRepository.count());

        map.put("gender",
                dashboardRepository.genderCount());

        map.put("religion",
                dashboardRepository.religionCount());

        map.put("state",
                dashboardRepository.stateCount());

        map.put("registration",
                dashboardRepository.registrationTrend());

        map.put("accepted",
                profileInterestRepository.countByStatus("ACCEPTED"));

        map.put("pending",
                profileInterestRepository.countByStatus("PENDING"));

        map.put("rejected",
                profileInterestRepository.countByStatus("REJECTED"));

        return map;

    }

}