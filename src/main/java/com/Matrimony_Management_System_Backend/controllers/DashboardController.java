package com.Matrimony_Management_System_Backend.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired
    DashboardService dashboardService;

    @GetMapping
    public Map<String,Object> dashboard(){

        return dashboardService.dashboard();

    }

}