package com.project.demo.controllers;

import com.project.demo.model.Order;
import com.project.demo.repository.OrderRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://127.0.0.1:5501")
public class OrderController {

@Autowired
    private OrderRepository repository;

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return repository.save(order);
    }

    @GetMapping
    public Iterable<Order> getOrders() {
        return repository.findAll();
    }

    @PostMapping("/bulk")
    public List<Order> addOrders(@RequestBody List<Order> orders) {
        return repository.saveAll(orders);
    }

    @GetMapping("/search")
    public List<Order> searchOrders(
        @RequestParam String q) {

    return repository
            .findByCustomerContainingIgnoreCase(q);
    }


    


}