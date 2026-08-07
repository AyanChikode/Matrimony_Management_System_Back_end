package com.Matrimony_Management_System_Backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.dtos.AdminDashboardDto;
import com.Matrimony_Management_System_Backend.service.AdminDashboardService;

@RestController
@RequestMapping("/admin/dashboard")
@CrossOrigin("*")
public class AdminDashboardController {

    @Autowired
    private AdminDashboardService service;

    @GetMapping
    public AdminDashboardDto dashboard() {

        return service.getDashboard();

    }

}