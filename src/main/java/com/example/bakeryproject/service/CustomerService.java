package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Customer;

import java.util.List;

public interface CustomerService {
    Customer create(Customer customer);
    List<Customer> getAll();
    Customer getById(Long id);
    Customer update(Long id, Customer updated);
    void delete(Long id);
}
