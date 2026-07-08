package com.Matrimony_Management_System_Backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Matrimony_Management_System_Backend.entities.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByCustomer_IdOrderByCreatedAtDesc(Integer customerId);

    List<Notification> findByCustomer_IdAndIsReadFalse(Integer customerId);

    Long countByCustomer_IdAndIsReadFalse(Integer customerId);

}