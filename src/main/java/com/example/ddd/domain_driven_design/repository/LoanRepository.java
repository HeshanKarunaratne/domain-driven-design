package com.example.ddd.domain_driven_design.repository;

import com.example.ddd.domain_driven_design.domain.loan.Loan;
import com.example.ddd.domain_driven_design.interfaces.Repository;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public interface LoanRepository extends Repository<Loan, UUID> {
}