package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.OrderCreateRequest;
import com.example.bakeryproject.entity.Order;
import com.example.bakeryproject.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order place(@Valid @RequestBody OrderCreateRequest req) {
        // NOTE: requires OrderService.placeOrder(OrderCreateRequest) method
        return orderService.placeOrder(req);
    }

    @GetMapping
    public List<Order> all() {
        return orderService.getAll();
    }

    @GetMapping("/{id}")
    public Order byId(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        orderService.delete(id);
    }
}
