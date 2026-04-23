package com.example.ddd.domain_driven_design.events.person;

import com.example.ddd.domain_driven_design.domain.common.DomainEvent;

import java.time.Instant;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class PersonCreatedEvent implements DomainEvent {

    private final UUID personId;
    private final Instant occurredOn = Instant.now();

    public PersonCreatedEvent(UUID personId) {
        this.personId = personId;
    }

    @Override
    public Instant occurredOn() {
        return occurredOn;
    }
}