package com.example.LoyaltyLiteApplication.web.dto;

import com.example.LoyaltyLiteApplication.domain.Transaction;
import com.example.LoyaltyLiteApplication.domain.TransactionType;

public record RedeemResponse(
        Long merchantId,
        Long customerId,
        Integer amount,
        TransactionType type,
        Integer pointsDelta
) {
    public static RedeemResponse from(Transaction t) {
        return new RedeemResponse(
                t.getMerchant().getId(),
                t.getCustomer().getId(),
                null,
                t.getType(),
                t.getPointsDelta()
        );
    }
}
