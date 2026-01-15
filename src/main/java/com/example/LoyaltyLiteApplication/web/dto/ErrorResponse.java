package com.example.LoyaltyLiteApplication.web.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String path,
        int status,
        String code,
        String message
) {}