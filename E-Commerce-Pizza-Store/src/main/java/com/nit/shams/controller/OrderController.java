package com.nit.shams.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.shams.dto.OrderRequestDto;
import com.nit.shams.model.Order;
import com.nit.shams.model.User;
import com.nit.shams.repository.UserRepository;
import com.nit.shams.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private UserRepository userRepository;
    
    @PostMapping
    public Order placeOrder(@RequestBody OrderRequestDto dto,
                            @AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        return orderService.placeOrder(dto, email);
    }
    
    @GetMapping
    public List<Order> getMyOrders(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        return orderService.getOrdersForCustomer(user.getId());
    }
}