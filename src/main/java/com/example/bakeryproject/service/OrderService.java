package com.example.bakeryproject.service;

import com.example.bakeryproject.dto.OrderCreateRequest;
import com.example.bakeryproject.entity.Order;

import java.util.List;

public interface OrderService {
    Order placeOrder(OrderCreateRequest req);
    List<Order> getAll();
    Order getById(Long id);
    void delete(Long id);
}
