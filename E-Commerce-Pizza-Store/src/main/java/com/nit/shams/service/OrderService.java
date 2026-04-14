package com.nit.shams.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nit.shams.dto.OrderItemRequest;
import com.nit.shams.dto.OrderRequestDto;
import com.nit.shams.model.Customer;
import com.nit.shams.model.Order;
import com.nit.shams.model.OrderItem;
import com.nit.shams.model.OrderItemTopping;
import com.nit.shams.model.Pizza;
import com.nit.shams.model.Topping;
import com.nit.shams.model.enums.OrderStatus;
import com.nit.shams.repository.CustomerRepository;
import com.nit.shams.repository.OrderItemRepository;
import com.nit.shams.repository.OrderItemToppingRepository;
import com.nit.shams.repository.OrderRepository;
import com.nit.shams.repository.PizzaRepository;
import com.nit.shams.repository.ToppingRepository;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private PizzaRepository pizzaRepository;
    @Autowired
    private ToppingRepository toppingRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private OrderItemToppingRepository orderItemToppingRepository;
    
    @Transactional
    public Order placeOrder(OrderRequestDto dto, String userEmail) {
        Customer customer = customerRepository.findByUserEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        
        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(OrderStatus.PENDING);
        
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        for (OrderItemRequest itemDto : dto.getItems()) {
            Pizza pizza = pizzaRepository.findById(itemDto.getPizzaId())
                    .orElseThrow(() -> new RuntimeException("Pizza not found"));
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setPizza(pizza);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setUnitPrice(pizza.getPrice());
            
            // Calculate toppings cost
            BigDecimal toppingsCost = BigDecimal.ZERO;
            if (itemDto.getToppingIds() != null) {
                for (Long toppingId : itemDto.getToppingIds()) {
                    Topping topping = toppingRepository.findById(toppingId)
                            .orElseThrow(() -> new RuntimeException("Topping not found"));
                    toppingsCost = toppingsCost.add(topping.getExtraPrice());
                    
                    // Link topping to order item
                    OrderItemTopping oit = new OrderItemTopping();
                    oit.setOrderItem(orderItem);
                    oit.setTopping(topping);
                    orderItem.getToppings().add(oit);
                }
            }
            BigDecimal itemTotal = pizza.getPrice().add(toppingsCost)
                    .multiply(BigDecimal.valueOf(itemDto.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
            order.getItems().add(orderItem);
        }
        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);
        
        // Save order items and toppings (cascade should handle, but safe)
        for (OrderItem item : savedOrder.getItems()) {
            orderItemRepository.save(item);
            for (OrderItemTopping oit : item.getToppings()) {
                oit.getId().setOrderItemId(item.getId());
                orderItemToppingRepository.save(oit);
            }
        }
        return savedOrder;
    }
    
    public List<Order> getOrdersForCustomer(Long userId) {
        return orderRepository.findByCustomerUserId(userId);
    }
}
