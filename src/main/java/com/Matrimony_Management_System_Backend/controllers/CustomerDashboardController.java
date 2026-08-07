package com.Matrimony_Management_System_Backend.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.repositories.ChatMessageRepository;
import com.Matrimony_Management_System_Backend.repositories.ProfileInterestRepository;

@RestController
@RequestMapping("/customer-dashboard")
@CrossOrigin("*")
public class CustomerDashboardController {

    @Autowired
    private ProfileInterestRepository profileInterestRepository;

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @GetMapping("/{customerId}")
    public ResponseEntity<Map<String, Object>> getDashboard(
            @PathVariable Integer customerId) {

        Map<String, Object> data = new HashMap<>();

        long sent =
                profileInterestRepository
                .findByFromCustomer_Id(customerId)
                .size();

        long received =
                profileInterestRepository
                .findByToCustomer_Id(customerId)
                .size();

        long matches =
                profileInterestRepository
                .findMutualMatches(customerId)
                .size();

        long unread =
                chatMessageRepository
                .findByReceiver_IdAndIsSeenFalse(customerId)
                .size();

        data.put("sentInterests", sent);
        data.put("receivedInterests", received);
        data.put("matches", matches);
        data.put("unreadMessages", unread);

        return ResponseEntity.ok(data);
    }
}