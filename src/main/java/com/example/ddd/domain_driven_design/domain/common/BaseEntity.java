package com.example.ddd.domain_driven_design.domain.common;

/**
 * @author Heshan Karunaratne
 */
public abstract class BaseEntity<ID> {

    protected ID id;

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }
}