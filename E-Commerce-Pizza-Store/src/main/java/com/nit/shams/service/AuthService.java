package com.nit.shams.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nit.shams.dto.RegisterRequest;
import com.nit.shams.model.Customer;
import com.nit.shams.model.User;
import com.nit.shams.repository.CustomerRepository;
import com.nit.shams.repository.UserRepository;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Transactional
    public void register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user = userRepository.save(user);
        
        // Only create Customer profile if role is CUSTOMER
        if (request.getRole().name().equals("CUSTOMER")) {
            Customer customer = new Customer();
            customer.setUser(user);
            customer.setName(request.getName());
            customer.setPhone(request.getPhone());
            customer.setAddress(request.getAddress());
            customerRepository.save(customer);
        }
    }
}
