package com.example.LoyaltyLiteApplication.service;

import com.example.LoyaltyLiteApplication.config.exception.BusinessException;
import com.example.LoyaltyLiteApplication.domain.Customer;
import com.example.LoyaltyLiteApplication.domain.Merchant;
import com.example.LoyaltyLiteApplication.domain.Transaction;
import com.example.LoyaltyLiteApplication.repo.CustomerRepository;
import com.example.LoyaltyLiteApplication.repo.TransactionRepository;
import com.example.LoyaltyLiteApplication.web.dto.CustomerCreateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final MerchantService merchantService;
    private final TransactionRepository transactionRepository;

    public CustomerService(
            CustomerRepository customerRepository,
            MerchantService merchantService,
            TransactionRepository transactionRepository
    ) {
        this.customerRepository = customerRepository;
        this.merchantService = merchantService;
        this.transactionRepository = transactionRepository;
    }

    public Customer create(CustomerCreateRequest request) {
        Customer customer = new Customer();
        customer.setFullName(request.getFullName());
        customer.setPhone(request.getPhone());
        return customerRepository.save(customer);
    }

    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "CUSTOMER_NOT_FOUND",
                        HttpStatus.NOT_FOUND.value(),
                        "Customer not found"
                ));
    }

    public Integer getBalance(Long customerId, Long merchantId) {
        Customer customer = getById(customerId);
        Merchant merchant = merchantService.getById(merchantId);
        return transactionRepository
                .getBalanceByCustomerAndMerchant(
                        customer.getId(),
                        merchant.getId()
                );
    }

    public Page<Transaction> getCustomerTransactions(
            Long customerId,
            Long merchantId,
            Pageable pageable
    ) {

        getById(customerId);
        merchantService.getById(merchantId);

        return transactionRepository
                .findByCustomerIdAndMerchantId(
                        customerId,
                        merchantId,
                        pageable
                );
    }
}