package com.project.demo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.project.demo.model.Order;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByCustomerContainingIgnoreCase(
            String customer);

}