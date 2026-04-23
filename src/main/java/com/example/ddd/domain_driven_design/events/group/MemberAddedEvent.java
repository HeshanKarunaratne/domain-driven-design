package com.example.ddd.domain_driven_design.events.group;

import com.example.ddd.domain_driven_design.domain.common.DomainEvent;

import java.time.Instant;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class MemberAddedEvent implements DomainEvent {

    private final UUID groupId;
    private final UUID memberId;
    private final Instant occurredOn = Instant.now();

    public MemberAddedEvent(UUID groupId, UUID memberId) {
        this.groupId = groupId;
        this.memberId = memberId;
    }

    public Instant occurredOn() {
        return occurredOn;
    }
}
