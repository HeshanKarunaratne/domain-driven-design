package com.example.ddd.domain_driven_design.interfaces;

import com.example.ddd.domain_driven_design.domain.common.DomainEvent;

import java.util.List;

/**
 * @author Heshan Karunaratne
 */
public interface DomainEventPublisher {
    void publish(List<DomainEvent> events);
}