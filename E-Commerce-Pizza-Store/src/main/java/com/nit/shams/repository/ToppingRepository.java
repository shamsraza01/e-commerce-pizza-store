package com.nit.shams.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.shams.model.Topping;

public interface ToppingRepository extends JpaRepository<Topping, Long> {
}
