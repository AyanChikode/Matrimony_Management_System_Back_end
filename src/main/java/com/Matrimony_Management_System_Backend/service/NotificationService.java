package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.Notification;

public interface NotificationService {

    Notification saveNotification(Notification notification);

    List<Notification> getNotifications(Integer customerId);

    List<Notification> getUnreadNotifications(Integer customerId);

    Long getUnreadCount(Integer customerId);

    Notification markAsRead(Long id);

}