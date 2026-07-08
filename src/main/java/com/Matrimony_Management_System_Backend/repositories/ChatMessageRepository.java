package com.Matrimony_Management_System_Backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Matrimony_Management_System_Backend.entities.ChatMessage;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

	List<ChatMessage> findBySender_IdAndReceiver_IdOrSender_IdAndReceiver_IdOrderBySentAtAsc(
            Integer sender1,
            Integer receiver1,
            Integer sender2,
            Integer receiver2
    );

    List<ChatMessage> findByReceiver_IdAndIsSeenFalse(
            Integer receiverId
    );
}
