package com.example.LoyaltyLiteApplication.repo;

import com.example.LoyaltyLiteApplication.domain.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
}
