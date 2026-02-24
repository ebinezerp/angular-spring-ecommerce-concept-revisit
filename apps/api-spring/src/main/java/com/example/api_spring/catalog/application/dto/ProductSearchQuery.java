package com.example.api_spring.catalog.application.dto;

import java.math.BigDecimal;

public record ProductSearchQuery(
        String query,
        String categorySlug,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        Boolean featured
) {
}
