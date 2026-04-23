package com.example.ddd.domain_driven_design.events.loan;

import com.example.ddd.domain_driven_design.domain.common.DomainEvent;

import java.time.Instant;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class InstallmentAddedEvent implements DomainEvent {

    private final UUID loanId;
    private final Instant occurredOn = Instant.now();

    public InstallmentAddedEvent(UUID loanId) {
        this.loanId = loanId;
    }

    public Instant occurredOn() {
        return occurredOn;
    }
}