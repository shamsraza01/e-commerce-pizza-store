package com.nit.shams.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.shams.model.Topping;
import com.nit.shams.service.ToppingService;

@RestController
@RequestMapping("/api/toppings")
public class ToppingController {
    @Autowired
    private ToppingService toppingService;
    
    @GetMapping
    public List<Topping> getAllToppings() {
        return toppingService.getAllToppings();
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Topping addTopping(@RequestBody Topping topping) {
        return toppingService.addTopping(topping);
    }
}
