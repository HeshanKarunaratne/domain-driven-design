package com.example.ddd.domain_driven_design.commands.loan;

import com.example.ddd.domain_driven_design.interfaces.Command;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public record CreateLoanCommand(UUID personId, BigDecimal amount) implements Command {
}