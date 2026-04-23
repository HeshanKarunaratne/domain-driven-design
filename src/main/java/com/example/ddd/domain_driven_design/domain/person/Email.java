package com.example.ddd.domain_driven_design.domain.person;

/**
 * @author Heshan Karunaratne
 */
public record Email(String value) {
    public Email {
        if (!value.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
    }
}