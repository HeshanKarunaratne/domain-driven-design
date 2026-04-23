package com.example.ddd.domain_driven_design.commands.group;

import com.example.ddd.domain_driven_design.interfaces.Command;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public record AddMemberCommand(UUID groupId, UUID personId) implements Command {
}