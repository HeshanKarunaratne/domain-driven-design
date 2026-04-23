package com.example.ddd.domain_driven_design.commands.person;

import com.example.ddd.domain_driven_design.interfaces.Command;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public record AddAddressCommand(UUID personId, String street, String city) implements Command {
}