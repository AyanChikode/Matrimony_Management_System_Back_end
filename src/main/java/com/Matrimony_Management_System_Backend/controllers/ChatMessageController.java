package com.Matrimony_Management_System_Backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.dtos.ChatMessageDto;
import com.Matrimony_Management_System_Backend.entities.ChatMessage;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.entities.Notification;
import com.Matrimony_Management_System_Backend.service.ChatMessageService;
import com.Matrimony_Management_System_Backend.service.CustomerService;
import com.Matrimony_Management_System_Backend.service.NotificationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/chat")
@CrossOrigin("*")
public class ChatMessageController {

    @Autowired
    private ChatMessageService chatService;
    
    @Autowired
    private NotificationService notificationService;

    @Autowired
    private CustomerService customerService;

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(
            @Valid @RequestBody ChatMessageDto dto){

        Customer sender =
                customerService.getCustomerById(dto.getSenderId());

        Customer receiver =
                customerService.getCustomerById(dto.getReceiverId());

        ChatMessage message =
                new ChatMessage();

        message.setSender(sender);
        message.setReceiver(receiver);
        message.setMessage(dto.getMessage());
        message.setSentAt(LocalDateTime.now());
        message.setIsSeen(false);

        ChatMessage saved =
                chatService.sendMessage(message);

        // ================= Notification =================

        Notification notification = new Notification();

        notification.setCustomer(receiver);
   
        notification.setTitle("New Message 💬");

        notification.setMessage(
                sender.getCustomerName() + " sent you a message.");

        notification.setType("CHAT");

        notificationService.saveNotification(notification);

        // ================================================

        return ResponseEntity.ok(saved);

    }

    @GetMapping("/conversation/{sender}/{receiver}")
    public ResponseEntity<List<ChatMessage>>
    getConversation(
            @PathVariable Integer sender,
            @PathVariable Integer receiver){

        return ResponseEntity.ok(
                chatService.getConversation(
                        sender,
                        receiver));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    delete(@PathVariable Long id){

        chatService.deleteMessage(id);

        return ResponseEntity.ok("Deleted");

    }

}