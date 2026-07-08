package com.Matrimony_Management_System_Backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.entities.Notification;
import com.Matrimony_Management_System_Backend.service.NotificationService;

@RestController
@RequestMapping("/notification")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    
    @GetMapping("/{customerId}")
    public ResponseEntity<List<Notification>> getNotifications(
            @PathVariable Integer customerId){

        return ResponseEntity.ok(
                notificationService.getNotifications(customerId));
    }

    @GetMapping("/unread/{customerId}")
    public ResponseEntity<Long> unreadCount(
            @PathVariable Integer customerId){

        return ResponseEntity.ok(
                notificationService.getUnreadCount(customerId));
    }

    @PutMapping("/read/{id}")
    public ResponseEntity<Notification> markAsRead(
            @PathVariable Long id){

        return ResponseEntity.ok(
                notificationService.markAsRead(id));
    }

}