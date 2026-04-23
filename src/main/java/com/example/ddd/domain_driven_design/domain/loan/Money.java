package com.example.ddd.domain_driven_design.domain.loan;

import java.math.BigDecimal;

/**
 * @author Heshan Karunaratne
 */
public record Money(BigDecimal amount) {
    public Money {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
}