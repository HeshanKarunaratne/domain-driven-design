package com.example.ddd.domain_driven_design.domain.loan;

import com.example.ddd.domain_driven_design.domain.common.AggregateRoot;
import com.example.ddd.domain_driven_design.events.loan.InstallmentAddedEvent;
import com.example.ddd.domain_driven_design.events.loan.LoanCreatedEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class Loan extends AggregateRoot<UUID> {

    private UUID personId;
    private Money totalAmount;
    private List<Installment> installments = new ArrayList<>();

    public Loan(UUID id, UUID personId, Money totalAmount) {
        this.id = id;
        this.personId = personId;
        this.totalAmount = totalAmount;

        registerEvent(new LoanCreatedEvent(id));
    }

    public void addInstallment(Installment installment) {
        installments.add(installment);
        registerEvent(new InstallmentAddedEvent(this.id));
    }
}