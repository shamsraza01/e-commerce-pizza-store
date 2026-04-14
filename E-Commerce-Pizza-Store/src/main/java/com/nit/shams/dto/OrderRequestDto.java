package com.nit.shams.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderRequestDto {
    private List<OrderItemRequest> items;
}
