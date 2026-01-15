package com.example.LoyaltyLiteApplication.repo;

import com.example.LoyaltyLiteApplication.domain.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    @Query("""
        select coalesce(sum(t.pointsDelta), 0)
        from Transaction t
        where t.customer.id = :customerId
    """)
    Integer getBalance(Long customerId);


    @Query("""
        select coalesce(sum(t.pointsDelta), 0)
        from Transaction t
        where t.customer.id = :customerId
          and t.merchant.id = :merchantId
    """)
    Integer getBalanceByCustomerAndMerchant(Long customerId, Long merchantId);

    Page<Transaction> findByCustomerIdAndMerchantId(
            Long customerId,
            Long merchantId,
            Pageable pageable
    );
}
