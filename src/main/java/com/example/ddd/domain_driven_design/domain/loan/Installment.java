package com.example.ddd.domain_driven_design.domain.loan;

import com.example.ddd.domain_driven_design.domain.common.BaseEntity;

import java.time.LocalDate;

/**
 * @author Heshan Karunaratne
 */
public class Installment extends BaseEntity<Long> {

    private Money amount;
    private LocalDate dueDate;

    public Installment(Money amount, LocalDate dueDate) {
        this.amount = amount;
        this.dueDate = dueDate;
    }
}