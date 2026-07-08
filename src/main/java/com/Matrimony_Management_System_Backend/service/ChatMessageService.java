package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.ChatMessage;

public interface ChatMessageService {

	ChatMessage sendMessage(ChatMessage message);

    List<ChatMessage> getConversation(
            Integer senderId,
            Integer receiverId
    );

    ChatMessage getMessage(Long id);

    void deleteMessage(Long id);
}
