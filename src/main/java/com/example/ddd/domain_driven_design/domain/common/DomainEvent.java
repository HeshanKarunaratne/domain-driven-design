package com.example.ddd.domain_driven_design.domain.common;

import java.time.Instant;

/**
 * @author Heshan Karunaratne
 */
public interface DomainEvent {
    Instant occurredOn();
}