package com.example.LoyaltyLiteApplication.web.dto;

import java.time.LocalDateTime;

public record MerchantResponse(
        Long id,
        String name,
        Boolean isActive,
        LocalDateTime createdAt
) {}
