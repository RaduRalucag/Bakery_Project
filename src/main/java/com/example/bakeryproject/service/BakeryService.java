package com.example.bakeryproject.service;

import com.example.bakeryproject.dto.BakeryCreateRequest;
import com.example.bakeryproject.entity.Bakery;
import jakarta.validation.Valid;

import java.util.List;

public interface BakeryService {
    Bakery create(@Valid BakeryCreateRequest bakery);
    List<Bakery> getAll();
    Bakery getById(Long id);
    Bakery update(Long id, Bakery updated);
    void delete(Long id);
}
