package com.example.api_spring.catalog.application.dto;

import java.util.UUID;

public record ProductAttributeDto(
        UUID id,
        String name,
        String value
) {
}
