package com.Matrimony_Management_System_Backend.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.Notification;
import com.Matrimony_Management_System_Backend.repositories.NotificationRepository;
import com.Matrimony_Management_System_Backend.service.NotificationService;

@Service
public class NotificationIMPL
        implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    public Notification saveNotification(Notification notification) {

        notification.setCreatedAt(LocalDateTime.now());

        return notificationRepository.save(notification);

    }

    @Override
    public List<Notification> getNotifications(Integer customerId) {

        return notificationRepository
                .findByCustomer_IdOrderByCreatedAtDesc(customerId);

    }

    @Override
    public List<Notification> getUnreadNotifications(Integer customerId) {

        return notificationRepository
                .findByCustomer_IdAndIsReadFalse(customerId);

    }

    @Override
    public Long getUnreadCount(Integer customerId) {

        return notificationRepository
                .countByCustomer_IdAndIsReadFalse(customerId);

    }

    @Override
    public Notification markAsRead(Long id) {

        Notification notification =
                notificationRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Notification not found"));

        notification.setIsRead(true);

        return notificationRepository.save(notification);

    }

}