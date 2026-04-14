package com.nit.shams.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.shams.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerUserId(Long userId);
}
