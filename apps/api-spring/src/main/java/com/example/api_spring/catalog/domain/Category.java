package com.example.api_spring.catalog.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Category {
    private final UUID id;
    private String name;
    private String slug;
    private String description;
    private UUID parentCategoryId;
    private boolean active;
    private int sortOrder;
    private final Instant createdAt;
    private Instant updatedAt;

    public Category(
            UUID id,
            String name,
            String slug,
            String description,
            UUID parentCategoryId,
            boolean active,
            int sortOrder,
            Instant createdAt,
            Instant updatedAt
    ) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.name = requireNonBlank(name, "name is required");
        this.slug = requireNonBlank(slug, "slug is required");
        this.description = description;
        this.parentCategoryId = parentCategoryId;
        this.active = active;
        this.sortOrder = sortOrder;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt is required");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt is required");
    }

    public static Category createNew(
            String name,
            String slug,
            String description,
            UUID parentCategoryId,
            int sortOrder
    ) {
        Instant now = Instant.now();
        return new Category(
                UUID.randomUUID(),
                name,
                slug,
                description,
                parentCategoryId,
                true,
                sortOrder,
                now,
                now
        );
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getDescription() {
        return description;
    }

    public UUID getParentCategoryId() {
        return parentCategoryId;
    }

    public boolean isActive() {
        return active;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void rename(String newName) {
        this.name = requireNonBlank(newName, "name is required");
        touch();
    }

    public void changeSlug(String newSlug) {
        this.slug = requireNonBlank(newSlug, "slug is required");
        touch();
    }

    public void updateDescription(String newDescription) {
        this.description = newDescription;
        touch();
    }

    public void moveToParent(UUID newParentCategoryId) {
        this.parentCategoryId = newParentCategoryId;
        touch();
    }

    public void changeSortOrder(int newSortOrder) {
        this.sortOrder = newSortOrder;
        touch();
    }

    public void activate() {
        this.active = true;
        touch();
    }

    public void deactivate() {
        this.active = false;
        touch();
    }

    private void touch() {
        this.updatedAt = Instant.now();
    }

    private static String requireNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value;
    }
}
