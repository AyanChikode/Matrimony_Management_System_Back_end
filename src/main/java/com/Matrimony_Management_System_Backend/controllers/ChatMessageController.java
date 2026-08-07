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
import com.Matrimony_Management_System_Backend.repositories.ChatMessageRepository;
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
    private CustomerService customerService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private ChatMessageRepository chatRepository;

    // ================= SEND =================

    @PostMapping("/send")
    public ResponseEntity<ChatMessage> sendMessage(
            @Valid @RequestBody ChatMessageDto dto) {

        Customer sender =
                customerService.getCustomerById(dto.getSenderId());

        Customer receiver =
                customerService.getCustomerById(dto.getReceiverId());

        ChatMessage message = new ChatMessage();

        message.setSender(sender);
        message.setReceiver(receiver);
        message.setMessage(dto.getMessage());
        message.setSentAt(LocalDateTime.now());
        message.setIsSeen(false);

        ChatMessage saved =
                chatService.sendMessage(message);

        Notification notification = new Notification();

        notification.setCustomer(receiver);
        notification.setTitle("New Message 💬");
        notification.setMessage(
                sender.getCustomerName() + " sent you a message."
        );
        notification.setType("CHAT");

        notificationService.saveNotification(notification);

        return ResponseEntity.ok(saved);
    }

    // ================= CONVERSATION =================

    @GetMapping("/conversation/{senderId}/{receiverId}")
    public ResponseEntity<List<ChatMessage>> getConversation(
            @PathVariable Integer senderId,
            @PathVariable Integer receiverId) {

        List<ChatMessage> list =
                chatRepository.getConversation(senderId, receiverId);

        return ResponseEntity.ok(list);
    }

    // ================= MARK AS SEEN =================

    @PutMapping("/seen/{receiverId}")
    public ResponseEntity<String> markAsSeen(
            @PathVariable Integer receiverId) {

        List<ChatMessage> list =
                chatRepository.findByReceiver_IdAndIsSeenFalse(receiverId);

        list.forEach(chat -> chat.setIsSeen(true));

        chatRepository.saveAll(list);

        return ResponseEntity.ok("Seen Updated");
    }

    // ================= DELETE =================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id) {

        chatService.deleteMessage(id);

        return ResponseEntity.ok("Message Deleted");
    }

}