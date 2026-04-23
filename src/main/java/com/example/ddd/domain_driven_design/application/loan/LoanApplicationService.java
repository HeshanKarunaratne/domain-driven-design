package com.example.ddd.domain_driven_design.application.loan;

import com.example.ddd.domain_driven_design.commands.loan.AddInstallmentCommand;
import com.example.ddd.domain_driven_design.commands.loan.CreateLoanCommand;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public interface LoanApplicationService {

    UUID createLoan(CreateLoanCommand command);

    void addInstallment(AddInstallmentCommand command);
}