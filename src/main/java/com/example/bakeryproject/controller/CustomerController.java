package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.CustomerCreateRequest;
import com.example.bakeryproject.entity.Customer;
import com.example.bakeryproject.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public Customer create(@Valid @RequestBody CustomerCreateRequest req) {
        Customer customer = new Customer();
        customer.setName(req.name());
        customer.setEmail(req.email());
        return customerService.create(customer);
    }

    @GetMapping
    public List<Customer> all() {
        return customerService.getAll();
    }

    @GetMapping("/{id}")
    public Customer byId(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @Valid @RequestBody Customer updated) {
        return customerService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        customerService.delete(id);
    }
}
