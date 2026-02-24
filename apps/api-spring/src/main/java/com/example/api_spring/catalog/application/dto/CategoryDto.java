package com.example.api_spring.catalog.application.dto;

import java.util.UUID;

public record CategoryDto(
        UUID id,
        String name,
        String slug,
        String description
) {
}
