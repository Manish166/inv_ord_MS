package com.backend.inventory.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
    
    public boolean isApplicableTo(Product product, Instant atTime) {
        if (atTime.isBefore(validFrom) || atTime.isAfter(validUntil)) {
            return false;
        }
        boolean matchesProduct = targetProductId != null && targetProductId.equals(product.id());
        boolean matchesCategory = targetCategory != null && targetCategory.equals(product.category());
        return matchesProduct || matchesCategory;
    }
    
    public BigDecimal calculateDiscount(BigDecimal unitPrice) {
        BigDecimal rawDiscount = switch (discountType) {
            case NONE -> BigDecimal.ZERO;
            case FIXED -> discountValue;
            case PERCENTAGE -> unitPrice.multiply(discountValue).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        };

        return rawDiscount.min(unitPrice);
    }
}