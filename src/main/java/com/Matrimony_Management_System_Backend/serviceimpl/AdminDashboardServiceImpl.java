package com.Matrimony_Management_System_Backend.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.dtos.AdminDashboardDto;
import com.Matrimony_Management_System_Backend.repositories.ChatMessageRepository;
import com.Matrimony_Management_System_Backend.repositories.CustomerProfilerepository;
import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.repositories.NotificationRepository;
import com.Matrimony_Management_System_Backend.repositories.ProfileInterestRepository;
import com.Matrimony_Management_System_Backend.service.AdminDashboardService;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerProfilerepository profileRepository;

    @Autowired
    private ProfileInterestRepository interestRepository;

    @Autowired
    private ChatMessageRepository chatRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    public AdminDashboardDto getDashboard() {

        AdminDashboardDto dto = new AdminDashboardDto();

        dto.setTotalCustomers(customerRepository.count());

        dto.setTotalProfiles(profileRepository.count());

        dto.setTotalInterests(interestRepository.count());

        dto.setTotalMatches(
                interestRepository.countByStatus("ACCEPTED")
        );

        dto.setTotalMessages(chatRepository.count());

        dto.setTotalNotifications(notificationRepository.count());

        return dto;
    }

}