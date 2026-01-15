package com.example.LoyaltyLiteApplication.web.dto;

import com.example.LoyaltyLiteApplication.domain.Transaction;
import com.example.LoyaltyLiteApplication.domain.TransactionType;

import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        Long merchantId,
        Integer amount,
        Integer pointsDelta,
        TransactionType type,
        LocalDateTime createdAt
) {
    public static TransactionResponse from(Transaction t) {
        return new TransactionResponse(
                t.getId(),
                t.getMerchant().getId(),
                t.getAmount(),
                t.getPointsDelta(),
                t.getType(),
                t.getCreatedAt()
        );
    }
}