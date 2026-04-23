package com.example.ddd.domain_driven_design.interfaces;

import java.util.Optional;

/**
 * @author Heshan Karunaratne
 */
public interface Repository<T, ID> {
    T save(T aggregate);

    Optional<T> findById(ID id);
}