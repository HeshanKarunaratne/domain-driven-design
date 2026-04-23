package com.example.ddd.domain_driven_design.commands.group;

import com.example.ddd.domain_driven_design.interfaces.Command;

/**
 * @author Heshan Karunaratne
 */
public record CreateGroupCommand(String name) implements Command {
}