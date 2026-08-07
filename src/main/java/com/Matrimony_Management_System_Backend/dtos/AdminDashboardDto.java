package com.Matrimony_Management_System_Backend.dtos;

import lombok.Data;

@Data
public class AdminDashboardDto {

    private Long totalCustomers;

    private Long totalProfiles;

    private Long totalInterests;

    private Long totalMatches;

    private Long totalMessages;

    private Long totalNotifications;

}
