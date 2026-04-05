package com.usedgoods.catalog.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class Listing {

    private final UUID id;
    private final UUID sellerId;
    private final Category category;
    private final String title;
    private final String description;
    private final BigDecimal price;
    private final Map<String, String> attributes;
    private final Instant createdAt;
    private ListingStatus status;

    public Listing(UUID sellerId,
                   Category category,
                   String title,
                   String description,
                   BigDecimal price,
                   Map<String, String> attributes) {
        this.id = UUID.randomUUID();
        this.sellerId = sellerId;
        this.category = category;
        this.title = title;
        this.description = description;
        this.price = price;
        this.attributes = attributes;
        this.createdAt = Instant.now();
        this.status = ListingStatus.ACTIVE;
    }

    public UUID getId() {
        return id;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public Category getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public ListingStatus getStatus() {
        return status;
    }

    public void markSold() {
        this.status = ListingStatus.SOLD;
    }
}
