package com.nit.shams.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.shams.model.OrderItemTopping;
import com.nit.shams.model.OrderItemToppingId;

public interface OrderItemToppingRepository extends JpaRepository<OrderItemTopping, OrderItemToppingId> {
}
