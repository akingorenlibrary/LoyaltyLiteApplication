package com.example.LoyaltyLiteApplication.service;

import com.example.LoyaltyLiteApplication.config.exception.BusinessException;
import com.example.LoyaltyLiteApplication.domain.Transaction;
import com.example.LoyaltyLiteApplication.domain.*;
import com.example.LoyaltyLiteApplication.repo.*;
import com.example.LoyaltyLiteApplication.web.dto.PurchaseRequest;
import com.example.LoyaltyLiteApplication.web.dto.RedeemRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;
    private final MerchantRepository merchantRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            CustomerRepository customerRepository,
            MerchantRepository merchantRepository
    ) {
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
        this.merchantRepository = merchantRepository;
    }

    public Transaction purchase(PurchaseRequest request) {

        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Merchant merchant = merchantRepository.findById(request.merchantId())
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        int points = request.amount() / 100;

        Transaction transaction = new Transaction();
        transaction.setCustomer(customer);
        transaction.setMerchant(merchant);
        transaction.setAmount(request.amount());
        transaction.setPointsDelta(points);
        transaction.setType(TransactionType.PURCHASE);

        return transactionRepository.save(transaction);
    }

    public Transaction redeem(RedeemRequest request) {

        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new BusinessException(
                        "CUSTOMER_NOT_FOUND",
                        HttpStatus.NOT_FOUND.value(),
                        "Customer not found"
                ));

        Merchant merchant = merchantRepository.findById(request.merchantId())
                .orElseThrow(() -> new BusinessException(
                        "MERCHANT_NOT_FOUND",
                        HttpStatus.NOT_FOUND.value(),
                        "Merchant not found"
                ));

        Integer balance = transactionRepository
                .getBalanceByCustomerAndMerchant(
                        customer.getId(),
                        request.merchantId()
                );

        if (balance < request.points()) {
            throw new BusinessException(
                    "INSUFFICIENT_POINTS",
                    HttpStatus.BAD_REQUEST.value(),
                    "Customer does not have enough points"
            );
        }

        Transaction transaction = new Transaction();
        transaction.setCustomer(customer);
        transaction.setMerchant(merchant);
        transaction.setAmount(null);
        transaction.setPointsDelta(-request.points());
        transaction.setType(TransactionType.REDEEM);

        return transactionRepository.save(transaction);
    }

}
