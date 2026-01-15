package com.example.LoyaltyLiteApplication.web.dto;

import jakarta.validation.constraints.NotNull;

public record MerchantStatusUpdateRequest(
        @NotNull Boolean isActive
) {}