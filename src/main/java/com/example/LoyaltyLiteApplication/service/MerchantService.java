package com.example.LoyaltyLiteApplication.service;

import com.example.LoyaltyLiteApplication.config.exception.BusinessException;
import com.example.LoyaltyLiteApplication.domain.Merchant;
import com.example.LoyaltyLiteApplication.repo.MerchantRepository;
import com.example.LoyaltyLiteApplication.web.dto.CreateMerchantRequest;
import com.example.LoyaltyLiteApplication.web.dto.MerchantStatusUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public MerchantService(MerchantRepository merchantRepository) {
        this.merchantRepository = merchantRepository;
    }

    public Merchant create(@Valid CreateMerchantRequest request) {
        Merchant merchant = new Merchant();
        merchant.setName(request.name());
        return merchantRepository.save(merchant);
    }

    public List<Merchant> getAll() {
        return merchantRepository.findAll();
    }

    public Merchant getById(Long id) {
        return merchantRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        "MERCHANT_NOT_FOUND",
                        HttpStatus.NOT_FOUND.value(),
                        "Merchant not found"
                ));
    }

    public Merchant updateStatus(Long id, MerchantStatusUpdateRequest request) {
        Merchant merchant = getById(id);
        merchant.setIsActive(request.isActive());
        return merchant;
    }
}
