package com.nit.shams.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.shams.model.Pizza;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {
    List<Pizza> findByIsAvailableTrue();
}
