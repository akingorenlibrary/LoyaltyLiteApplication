package com.example.LoyaltyLiteApplication.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateMerchantRequest(
                                    @NotBlank
                                    @Size(max = 120)
                                    String name
) {}