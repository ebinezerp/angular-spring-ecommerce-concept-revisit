package com.example.api_spring.catalog.application.dto;

import java.util.List;
import java.util.UUID;

public record ProductDetailDto(
        UUID id,
        String name,
        String slug,
        String shortDescription,
        String description,
        String brand,
        String categorySlug,
        String status,
        boolean featured,
        List<ProductVariantDto> variants,
        List<ProductImageDto> images,
        List<ProductAttributeDto> attributes
) {
}
