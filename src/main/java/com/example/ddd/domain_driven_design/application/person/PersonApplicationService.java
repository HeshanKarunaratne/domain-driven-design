package com.example.ddd.domain_driven_design.application.person;

import com.example.ddd.domain_driven_design.commands.person.AddAddressCommand;
import com.example.ddd.domain_driven_design.commands.person.CreatePersonCommand;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public interface PersonApplicationService {

    UUID createPerson(CreatePersonCommand command);

    void addAddress(AddAddressCommand command);
}