package com.Matrimony_Management_System_Backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.Response.CustomerResponse;
import com.Matrimony_Management_System_Backend.dtos.CustomerDto;
import com.Matrimony_Management_System_Backend.entities.*;
import com.Matrimony_Management_System_Backend.service.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customers")
@CrossOrigin
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired     
    private PasswordEncoder passwordEncoder;

    // ================= REGISTER CUSTOMER =================

    @PostMapping("/register")
    public ResponseEntity<Customer> saveCustomer( @Valid @RequestBody CustomerDto customerDto) {


        Customer customer = new Customer();

        customer.setCustomerName(customerDto.getCustomerName());
        customer.setEmail(customerDto.getEmail());

        customer.setPassword(passwordEncoder.encode(customerDto.getPassword()));

        customer.setPhoneNo(customerDto.getPhoneNo());


        customer.setCreatedAt(LocalDateTime.now());

        customer.setRole(Role.CUSTOMER);


        Customer savedCustomer = customerService.saveCustomer(customer);

//        CustomerResponse response = mapToResponse(savedCustomer);

        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    // ================= GET ALL CUSTOMERS =================

    @GetMapping("/list")
    public ResponseEntity<List<Customer>> getAllCustomer() {

        List<Customer> customers = customerService.getAllCustomer();

        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    // ================= GET CUSTOMER BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(
            @PathVariable("id") int id) {

        Customer customer = customerService.getCustomerById(id);

        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

//        CustomerResponse response = mapToResponse(customer);

        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    // ================= DELETE CUSTOMER =================

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCustomerById(
            @PathVariable("id") int id) {

        Customer customer = customerService.getCustomerById(id);

        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        customerService.deleteCustomerById(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    // ================= UPDATE CUSTOMER =================

    @PutMapping("/update/{id}")
    public ResponseEntity<Customer> updateCustomerById(
            @PathVariable("id") int id,
            @Valid @RequestBody CustomerDto customerDto) {

        Customer customer = customerService.getCustomerById(id);

        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }





        customer.setCustomerName(customerDto.getCustomerName());

        customer.setEmail(customerDto.getEmail());

        customer.setPassword(passwordEncoder.encode(customerDto.getPassword()));

        customer.setPhoneNo(customerDto.getPhoneNo());

        customer.setUpdatedAt(LocalDateTime.now());

        customer.setRole(Role.CUSTOMER);


        Customer updatedCustomer = customerService.saveCustomer(customer);

//        CustomerResponse response = mapToResponse(updatedCustomer);

        return new ResponseEntity<>(updatedCustomer, HttpStatus.OK);
    }
    
    

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<Customer>> searchCustomer(
            @PathVariable String keyword){

        return ResponseEntity.ok(
                customerService.searchCustomer(keyword));

    }
    
    @PutMapping("/block/{id}")
    public ResponseEntity<Customer> blockCustomer(
            @PathVariable Integer id){

        return ResponseEntity.ok(
                customerService.blockCustomer(id));

    }
    
    @PutMapping("/unblock/{id}")
    public ResponseEntity<Customer> unblockCustomer(
            @PathVariable Integer id){

        return ResponseEntity.ok(
                customerService.unblockCustomer(id));

    }
    
    
    
    
   
}