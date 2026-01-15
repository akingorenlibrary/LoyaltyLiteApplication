package com.example.LoyaltyLiteApplication.web.controller;

import com.example.LoyaltyLiteApplication.domain.Transaction;
import com.example.LoyaltyLiteApplication.service.TransactionService;
import com.example.LoyaltyLiteApplication.web.dto.PurchaseRequest;
import com.example.LoyaltyLiteApplication.web.dto.PurchaseResponse;
import com.example.LoyaltyLiteApplication.web.dto.RedeemRequest;
import com.example.LoyaltyLiteApplication.web.dto.RedeemResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/purchase")
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseResponse purchase(@RequestBody PurchaseRequest request) {
        Transaction t = transactionService.purchase(request);
        return PurchaseResponse.from(t);
    }

    @PostMapping("/redeem")
    @ResponseStatus(HttpStatus.CREATED)
    public RedeemResponse redeem(@RequestBody RedeemRequest request) {
        Transaction t = transactionService.redeem(request);
        return RedeemResponse.from(t);
    }
}
