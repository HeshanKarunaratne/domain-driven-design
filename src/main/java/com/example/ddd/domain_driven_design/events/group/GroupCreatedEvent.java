package com.example.ddd.domain_driven_design.events.group;

import com.example.ddd.domain_driven_design.domain.common.DomainEvent;

import java.time.Instant;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class GroupCreatedEvent implements DomainEvent {

    private final UUID groupId;
    private final Instant occurredOn = Instant.now();

    public GroupCreatedEvent(UUID groupId) {
        this.groupId = groupId;
    }

    public Instant occurredOn() {
        return occurredOn;
    }
}