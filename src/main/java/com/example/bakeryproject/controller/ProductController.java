package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.ProductCreateRequest;
import com.example.bakeryproject.entity.Product;
import com.example.bakeryproject.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product create(@Valid @RequestBody ProductCreateRequest req) {
        Product product = new Product();
        product.setName(req.name());
        product.setPrice(req.price());
        return productService.create(product, req.bakeryId());
    }

    @GetMapping
    public List<Product> all() {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public Product byId(@PathVariable Long id) {
        return productService.getById(id);
    }

    @GetMapping("/by-bakery/{bakeryId}")
    public List<Product> byBakery(@PathVariable Long bakeryId) {
        return productService.getByBakery(bakeryId);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody Product updated) {
        return productService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}