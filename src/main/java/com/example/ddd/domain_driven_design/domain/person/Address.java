package com.example.ddd.domain_driven_design.domain.person;

import com.example.ddd.domain_driven_design.domain.common.BaseEntity;

/**
 * @author Heshan Karunaratne
 */
public class Address extends BaseEntity<Long> {

    private String street;
    private String city;

    public Address(String street, String city) {
        this.street = street;
        this.city = city;
    }
}