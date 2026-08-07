package com.Matrimony_Management_System_Backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Matrimony_Management_System_Backend.entities.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    @Query("""
            SELECT c
            FROM ChatMessage c
            WHERE
            (c.sender.id = :senderId AND c.receiver.id = :receiverId)
            OR
            (c.sender.id = :receiverId AND c.receiver.id = :senderId)
            ORDER BY c.sentAt ASC
            """)
    List<ChatMessage> getConversation(
            Integer senderId,
            Integer receiverId
    );

    List<ChatMessage> findByReceiver_IdAndIsSeenFalse(Integer receiverId);

}