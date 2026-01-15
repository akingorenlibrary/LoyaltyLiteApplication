package com.example.LoyaltyLiteApplication.web.dto;

public record PurchaseRequest(
        Long merchantId,
        Long customerId,
        Integer amount
) {}