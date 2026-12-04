package com.backend.inventory.models;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

public record Promotion(
    String id,
    String name,
    DiscountType discountType,
    BigDecimal discountValue,
    String targetProductId,
    String targetCategory,
    Instant validFrom,
    Instant validUntil
) {
    public Promotion {
        Objects.requireNonNull(name, "Promotion name is required.");
        Objects.requireNonNull(discountType, "Promotion discountType is required.");
        Objects.requireNonNull(targetProductId, "Product ID is required.");
        Objects.requireNonNull(validFrom, "Promotion period start time is required.");
        Objects.requireNonNull(validUntil, "Product period end time is required.");
        
        switch (discountType) {
            case NONE -> discountValue = BigDecimal.ZERO;
            case FIXED -> {
                Objects.requireNonNull(discountValue, "Discount value is required for FIXED discount.");
                if (discountValue.compareTo(BigDecimal.ZERO) < 0) {
                    throw new IllegalArgumentException("Fixed discount cannot be negative.");
                }
            }
            case PERCENTAGE -> {
                Objects.requireNonNull(discountValue, "Discount value is required for PERCENTAGE discount.");
                if (discountValue.compareTo(BigDecimal.ZERO) < 0 || discountValue.compareTo(BigDecimal.valueOf(100))>0) {
                    throw new IllegalArgumentException("Fixed discount cannot be negative or above 100.");
                }
            }
        }
    }
}