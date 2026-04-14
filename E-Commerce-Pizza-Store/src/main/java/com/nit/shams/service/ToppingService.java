package com.nit.shams.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.shams.model.Topping;
import com.nit.shams.repository.ToppingRepository;

@Service
public class ToppingService {
    @Autowired
    private ToppingRepository toppingRepository;
    
    public List<Topping> getAllToppings() {
        return toppingRepository.findAll();
    }
    
    public Topping addTopping(Topping topping) {
        return toppingRepository.save(topping);
    }
}
