package com.example.ddd.domain_driven_design.domain.person;

import com.example.ddd.domain_driven_design.domain.common.AggregateRoot;
import com.example.ddd.domain_driven_design.events.person.AddressAddedEvent;
import com.example.ddd.domain_driven_design.events.person.PersonCreatedEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class Person extends AggregateRoot<UUID> {

    private String name;
    private Email email;
    private final List<Address> addresses = new ArrayList<>();

    public Person(UUID id, String name, Email email) {
        this.id = id;
        this.name = name;
        this.email = email;

        registerEvent(new PersonCreatedEvent(id));
    }

    public void addAddress(Address address) {
        addresses.add(address);
        registerEvent(new AddressAddedEvent(this.id));
    }
}