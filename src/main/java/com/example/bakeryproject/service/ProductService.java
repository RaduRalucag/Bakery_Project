package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Product;

import java.util.List;

public interface ProductService {
    Product create(Product product, Long bakeryId);
    List<Product> getAll();
    Product getById(Long id);
    List<Product> getByBakery(Long bakeryId);
    Product update(Long id, Product updated);
    void delete(Long id);
}
