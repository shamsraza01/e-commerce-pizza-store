package com.nit.shams.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.shams.model.Pizza;
import com.nit.shams.repository.PizzaRepository;

@Service
public class PizzaService {
    @Autowired
    private PizzaRepository pizzaRepository;
    
    public List<Pizza> getAllAvailablePizzas() {
        return pizzaRepository.findByIsAvailableTrue();
    }
    
    public List<Pizza> getAllPizzas() {
        return pizzaRepository.findAll();
    }
    
    public Pizza getPizzaById(Long id) {
        return pizzaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pizza not found"));
    }
    
    public Pizza addPizza(Pizza pizza) {
        return pizzaRepository.save(pizza);
    }
    
    public Pizza updatePizza(Long id, Pizza pizzaDetails) {
        Pizza pizza = getPizzaById(id);
        pizza.setName(pizzaDetails.getName());
        pizza.setDescription(pizzaDetails.getDescription());
        pizza.setPrice(pizzaDetails.getPrice());
        pizza.setIsAvailable(pizzaDetails.getIsAvailable());
        return pizzaRepository.save(pizza);
    }
    
    public void deletePizza(Long id) {
        pizzaRepository.deleteById(id);
    }
}