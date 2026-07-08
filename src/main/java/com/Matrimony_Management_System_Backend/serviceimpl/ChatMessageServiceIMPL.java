package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.ChatMessage;
import com.Matrimony_Management_System_Backend.repositories.ChatMessageRepository;
import com.Matrimony_Management_System_Backend.service.ChatMessageService;

@Service
public class ChatMessageServiceIMPL implements ChatMessageService {

	 @Autowired
	    private ChatMessageRepository repository;

	    @Override
	    public ChatMessage sendMessage(ChatMessage message) {

	        return repository.save(message);

	    }

	    @Override
	    public List<ChatMessage> getConversation(
	            Integer senderId,
	            Integer receiverId) {

	        return repository
	                .findBySender_IdAndReceiver_IdOrSender_IdAndReceiver_IdOrderBySentAtAsc(
	                        senderId,
	                        receiverId,
	                        receiverId,
	                        senderId);

	    }

	    @Override
	    public ChatMessage getMessage(Long id) {

	        return repository.findById(id)
	                .orElseThrow(()->
	                        new ResourceNotFoundException(
	                                "Message Not Found"));

	    }

	    @Override
	    public void deleteMessage(Long id) {

	        repository.deleteById(id);

	    }

	}