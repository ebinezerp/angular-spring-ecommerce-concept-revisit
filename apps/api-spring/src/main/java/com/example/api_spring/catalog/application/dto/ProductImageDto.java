package com.example.api_spring.catalog.application.dto;

import java.util.UUID;

public record ProductImageDto(
        UUID id,
        String url,
        String altText,
        int sortOrder,
        boolean primary,
        UUID productVariantId
) {
}
