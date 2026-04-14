package com.nit.shams.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.shams.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
