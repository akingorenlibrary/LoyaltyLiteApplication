package com.example.LoyaltyLiteApplication.web.controller;

import com.example.LoyaltyLiteApplication.domain.Customer;
import com.example.LoyaltyLiteApplication.service.CustomerService;
import com.example.LoyaltyLiteApplication.web.dto.BalanceResponse;
import com.example.LoyaltyLiteApplication.web.dto.CustomerCreateRequest;
import com.example.LoyaltyLiteApplication.web.dto.CustomerResponse;
import com.example.LoyaltyLiteApplication.web.dto.TransactionResponse;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(@Valid @RequestBody CustomerCreateRequest request) {
        Customer customer = customerService.create(request);
        return toResponse(customer);
    }

    @GetMapping("/{id}")
    public CustomerResponse getById(@PathVariable Long id) {
        Customer customer = customerService.getById(id);
        return toResponse(customer);
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getPhone(),
                customer.getCreatedAt()
        );
    }

    @GetMapping("/{id}/balance")
    public BalanceResponse getBalance(
            @PathVariable Long id,
            @RequestParam Long merchantId
    ) {
        return new BalanceResponse(
                customerService.getBalance(id, merchantId)
        );
    }

    @GetMapping("/{id}/transactions")
    public Page<TransactionResponse> getTransactions(
            @PathVariable Long id,
            @RequestParam Long merchantId,
            @PageableDefault(size = 20, sort = "createdAt") Pageable pageable
    ) {
        return customerService
                .getCustomerTransactions(id, merchantId, pageable)
                .map(TransactionResponse::from);
    }
}