package com.example.LoyaltyLiteApplication.web.dto;

public record RedeemRequest(
        Long merchantId,
        Long customerId,
        Integer points
) {}
