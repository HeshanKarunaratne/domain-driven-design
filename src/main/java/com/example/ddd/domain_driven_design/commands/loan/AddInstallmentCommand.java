package com.example.ddd.domain_driven_design.commands.loan;

import com.example.ddd.domain_driven_design.interfaces.Command;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public record AddInstallmentCommand(UUID loanId,
                                    BigDecimal amount,
                                    LocalDate dueDate) implements Command {
}