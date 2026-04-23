package com.example.ddd.domain_driven_design.events.loan;

import com.example.ddd.domain_driven_design.domain.common.DomainEvent;

import java.time.Instant;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class LoanCreatedEvent implements DomainEvent {

    private final UUID loanId;
    private final Instant occurredOn = Instant.now();

    public LoanCreatedEvent(UUID loanId) {
        this.loanId = loanId;
    }

    public Instant occurredOn() {
        return occurredOn;
    }
}