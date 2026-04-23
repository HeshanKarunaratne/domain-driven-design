package com.example.ddd.domain_driven_design.application.person;

import com.example.ddd.domain_driven_design.commands.person.AddAddressCommand;
import com.example.ddd.domain_driven_design.commands.person.CreatePersonCommand;
import com.example.ddd.domain_driven_design.domain.person.Address;
import com.example.ddd.domain_driven_design.domain.person.Email;
import com.example.ddd.domain_driven_design.domain.person.Person;
import com.example.ddd.domain_driven_design.interfaces.DomainEventPublisher;
import com.example.ddd.domain_driven_design.repository.PersonRepository;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class PersonApplicationServiceImpl implements PersonApplicationService {

    private final PersonRepository personRepository;
    private final DomainEventPublisher eventPublisher;

    public PersonApplicationServiceImpl(PersonRepository personRepository,
                                        DomainEventPublisher eventPublisher) {
        this.personRepository = personRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public UUID createPerson(CreatePersonCommand command) {

        Person person = new Person(
                UUID.randomUUID(),
                command.name(),
                new Email(command.email())
        );

        personRepository.save(person);

        eventPublisher.publish(person.getDomainEvents());
        person.clearEvents();

        return person.getId();
    }

    @Override
    public void addAddress(AddAddressCommand command) {

        Person person = personRepository.findById(command.personId())
                .orElseThrow(() -> new IllegalArgumentException("Person not found"));

        person.addAddress(new Address(command.street(), command.city()));

        personRepository.save(person);

        eventPublisher.publish(person.getDomainEvents());
        person.clearEvents();
    }
}