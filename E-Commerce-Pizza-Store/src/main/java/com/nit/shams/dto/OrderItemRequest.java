package com.nit.shams.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderItemRequest {
    private Long pizzaId;
    private Integer quantity;
    private List<Long> toppingIds;  // optional
}
