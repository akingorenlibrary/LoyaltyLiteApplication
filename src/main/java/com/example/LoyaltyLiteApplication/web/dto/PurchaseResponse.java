package com.example.LoyaltyLiteApplication.web.dto;

import com.example.LoyaltyLiteApplication.domain.Transaction;
import com.example.LoyaltyLiteApplication.domain.TransactionType;

public record PurchaseResponse(
        Long merchantId,
        Long customerId,
        Integer amount,
        TransactionType type,
        Integer pointsDelta
) {
    public static PurchaseResponse from(Transaction t) {
        return new PurchaseResponse(
                t.getMerchant().getId(),
                t.getCustomer().getId(),
                t.getAmount(),
                t.getType(),
                t.getPointsDelta()
        );
    }
}