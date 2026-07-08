package com.Matrimony_Management_System_Backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.dtos.ProfileInterestDto;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.entities.Notification;
import com.Matrimony_Management_System_Backend.entities.ProfileInterest;
import com.Matrimony_Management_System_Backend.repositories.ProfileInterestRepository;
import com.Matrimony_Management_System_Backend.service.CustomerService;
import com.Matrimony_Management_System_Backend.service.NotificationService;
import com.Matrimony_Management_System_Backend.service.ProfileInterestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/profileinterest")
@CrossOrigin("*")
public class ProfileInterestController {

    @Autowired
    private ProfileInterestService profileInterestService;
    
    @Autowired
    private NotificationService notificationService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ProfileInterestRepository profileInterestRepository;

    // ================= SEND INTEREST ==================

    @PostMapping("/register")
    public ResponseEntity<?> sendInterest(
            @Valid @RequestBody ProfileInterestDto dto) {

        boolean alreadyExists =
                profileInterestRepository.existsByFromCustomer_IdAndToCustomer_Id(
                        dto.getFrom_customer_id(),
                        dto.getTo_customer_id());

        if (alreadyExists) {
            return ResponseEntity.badRequest()
                    .body("Interest already sent.");
        }

        Customer fromCustomer =
                customerService.getCustomerById(dto.getFrom_customer_id());

        Customer toCustomer =
                customerService.getCustomerById(dto.getTo_customer_id());

        ProfileInterest interest = new ProfileInterest();

        interest.setFromCustomer(fromCustomer);
        interest.setToCustomer(toCustomer);
        interest.setStatus("PENDING");
        interest.setCreatedAt(LocalDateTime.now());
        interest.setUpdatedAt(LocalDateTime.now());

        ProfileInterest saved =
                profileInterestService.saveProfileInterest(interest);
        
        Notification notification = new Notification();

        notification.setCustomer(toCustomer);

        notification.setTitle("New Interest ❤️");

        notification.setMessage(
                fromCustomer.getCustomerName()
                + " sent you an interest.");

        notification.setType("INTEREST");

        notificationService.saveNotification(notification);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ================= ALL INTERESTS ==================

    @GetMapping("/list")
    public ResponseEntity<List<ProfileInterest>> getAll() {

        return ResponseEntity.ok(
                profileInterestService.getAllProfileInterests());

    }

    // ================= GET BY ID ==================

    @GetMapping("/{id}")
    public ResponseEntity<ProfileInterest> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                profileInterestService.getProfileInterestById(id));

    }

    // ================= SENT ==================

    @GetMapping("/sent/{customerId}")
    public ResponseEntity<List<ProfileInterest>> sentInterest(
            @PathVariable Integer customerId) {

        return ResponseEntity.ok(
                profileInterestRepository.findByFromCustomer_Id(customerId));

    }

    // ================= RECEIVED ==================

    @GetMapping("/received/{customerId}")
    public ResponseEntity<List<ProfileInterest>> receivedInterest(
            @PathVariable Integer customerId) {

        return ResponseEntity.ok(
                profileInterestRepository.findByToCustomer_Id(customerId));

    }

 // ================= ACCEPT ==================

    @PutMapping("/accept/{id}")
    public ResponseEntity<ProfileInterest> acceptInterest(
            @PathVariable Long id) {

        ProfileInterest interest =
                profileInterestRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Interest Not Found"));

        interest.setStatus("ACCEPTED");
        interest.setUpdatedAt(LocalDateTime.now());

        ProfileInterest updated =
                profileInterestRepository.save(interest);

        // Notification for sender
        Notification notification = new Notification();

        notification.setCustomer(updated.getFromCustomer());

        notification.setTitle("Interest Accepted ❤️");

        notification.setMessage(
                updated.getToCustomer().getCustomerName()
                + " accepted your interest.");

        notification.setType("MATCH");

        notificationService.saveNotification(notification);

        return ResponseEntity.ok(updated);
    }

    // ================= REJECT ==================

    @PutMapping("/reject/{id}")
    public ResponseEntity<ProfileInterest> rejectInterest(
            @PathVariable Long id) {

        ProfileInterest interest =
                profileInterestRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Interest Not Found"));

        interest.setStatus("REJECTED");
        interest.setUpdatedAt(LocalDateTime.now());

        return ResponseEntity.ok(
                profileInterestRepository.save(interest));
    }

    // ================= DELETE ==================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInterest(
            @PathVariable Long id) {

        profileInterestService.deleteProfileInterestById(id);

        return ResponseEntity.ok("Interest Deleted Successfully");
    }
    
    @GetMapping("/matches/{customerId}")
    public ResponseEntity<List<ProfileInterest>> getMutualMatches(
            @PathVariable Integer customerId){

        return ResponseEntity.ok(
                profileInterestService.getMutualMatches(customerId));

    }

}

