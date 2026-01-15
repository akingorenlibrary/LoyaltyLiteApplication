package com.example.LoyaltyLiteApplication.web.controller;

import com.example.LoyaltyLiteApplication.domain.Merchant;
import com.example.LoyaltyLiteApplication.service.MerchantService;
import com.example.LoyaltyLiteApplication.web.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchants")
public class MerchantController {

    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MerchantResponse create(@Valid @RequestBody CreateMerchantRequest request) {
        return toResponse(merchantService.create(request));
    }

    @GetMapping
    public List<MerchantResponse> getAll() {
        return merchantService.getAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public MerchantResponse getById(@PathVariable Long id) {
        return toResponse(merchantService.getById(id));
    }

    @PatchMapping("/{id}/status")
    public MerchantResponse updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody MerchantStatusUpdateRequest request) {

        return toResponse(merchantService.updateStatus(id, request));
    }

    private MerchantResponse toResponse(Merchant merchant) {
        return new MerchantResponse(
                merchant.getId(),
                merchant.getName(),
                merchant.getIsActive(),
                merchant.getCreatedAt()
        );
    }
}
