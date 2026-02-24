package com.example.api_spring.catalog.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductSummaryDto(
        UUID id,
        String name,
        String slug,
        String shortDescription,
        String brand,
        BigDecimal minPrice,
        String currency,
        String primaryImageUrl,
        boolean featured
) {
}
