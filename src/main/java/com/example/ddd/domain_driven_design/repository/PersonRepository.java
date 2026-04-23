package com.example.ddd.domain_driven_design.repository;

import com.example.ddd.domain_driven_design.domain.person.Person;
import com.example.ddd.domain_driven_design.interfaces.Repository;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public interface PersonRepository extends Repository<Person, UUID> {
}
