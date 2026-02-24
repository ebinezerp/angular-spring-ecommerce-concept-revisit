package com.example.api_spring.catalog.application.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record ProductVariantDto(
        UUID id,
        String sku,
        String title,
        BigDecimal price,
        String currency,
        boolean active,
        List<VariantOptionDto> options
) {
}
