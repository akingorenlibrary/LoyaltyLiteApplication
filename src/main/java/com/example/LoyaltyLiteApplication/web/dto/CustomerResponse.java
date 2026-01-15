package com.example.LoyaltyLiteApplication.web.dto;

import java.time.LocalDateTime;

public record CustomerResponse(
        Long id,
        String fullName,
        String phone,
        LocalDateTime createdAt
) {}
