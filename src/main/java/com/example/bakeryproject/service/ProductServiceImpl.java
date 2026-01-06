package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.entity.Product;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.BakeryRepository;
import com.example.bakeryproject.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final BakeryRepository bakeryRepository;

    public ProductServiceImpl(ProductRepository productRepository, BakeryRepository bakeryRepository) {
        this.productRepository = productRepository;
        this.bakeryRepository = bakeryRepository;
    }

    @Override
    public Product create(Product product, Long bakeryId) {
        Bakery bakery = bakeryRepository.findById(bakeryId)
                .orElseThrow(() -> new ResourceNotFoundException("Bakery not found: " + bakeryId));
        product.setBakery(bakery);
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
    }

    @Override
    public List<Product> getByBakery(Long bakeryId) {
        return productRepository.findAll().stream()
                .filter(p -> p.getBakery() != null && bakeryId.equals(p.getBakery().getId()))
                .toList();
    }

    @Override
    public Product update(Long id, Product updated) {
        Product existing = getById(id);
        existing.setName(updated.getName());
        existing.setPrice(updated.getPrice());
        return productRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Product existing = getById(id);
        productRepository.delete(existing);
    }
}
