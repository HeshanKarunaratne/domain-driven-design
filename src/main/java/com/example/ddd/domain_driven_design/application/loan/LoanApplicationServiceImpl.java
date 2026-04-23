package com.example.ddd.domain_driven_design.application.loan;

import com.example.ddd.domain_driven_design.commands.loan.AddInstallmentCommand;
import com.example.ddd.domain_driven_design.commands.loan.CreateLoanCommand;
import com.example.ddd.domain_driven_design.domain.loan.Installment;
import com.example.ddd.domain_driven_design.domain.loan.Loan;
import com.example.ddd.domain_driven_design.domain.loan.Money;
import com.example.ddd.domain_driven_design.interfaces.DomainEventPublisher;
import com.example.ddd.domain_driven_design.repository.LoanRepository;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private final LoanRepository loanRepository;
    private final DomainEventPublisher eventPublisher;

    public LoanApplicationServiceImpl(LoanRepository loanRepository,
                                      DomainEventPublisher eventPublisher) {
        this.loanRepository = loanRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public UUID createLoan(CreateLoanCommand command) {

        Loan loan = new Loan(
                UUID.randomUUID(),
                command.personId(),
                new Money(command.amount())
        );

        loanRepository.save(loan);

        eventPublisher.publish(loan.getDomainEvents());
        loan.clearEvents();

        return loan.getId();
    }

    @Override
    public void addInstallment(AddInstallmentCommand command) {

        Loan loan = loanRepository.findById(command.loanId())
                .orElseThrow(() -> new IllegalArgumentException("Loan not found"));

        loan.addInstallment(
                new Installment(
                        new Money(command.amount()),
                        command.dueDate()
                )
        );

        loanRepository.save(loan);

        eventPublisher.publish(loan.getDomainEvents());
        loan.clearEvents();
    }
}