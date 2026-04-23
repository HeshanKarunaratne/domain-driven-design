package com.example.ddd.domain_driven_design.commands.person;

import com.example.ddd.domain_driven_design.interfaces.Command;

/**
 * @author Heshan Karunaratne
 */
public record CreatePersonCommand(String name, String email) implements Command {
}