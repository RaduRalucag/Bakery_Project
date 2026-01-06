package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.BakeryCreateRequest;
import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.service.BakeryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bakeries")
public class BakeryController {

    private final BakeryService bakeryService;

    public BakeryController(BakeryService bakeryService) {
        this.bakeryService = bakeryService;
    }

    @PostMapping
    public Bakery create(@Valid @RequestBody BakeryCreateRequest req) {
        return bakeryService.create(req);
    }

    @GetMapping
    public List<Bakery> all() {
        return bakeryService.getAll();
    }

    @GetMapping("/{id}")
    public Bakery byId(@PathVariable Long id) {
        return bakeryService.getById(id);
    }

    @PutMapping("/{id}")
    public Bakery update(@PathVariable Long id, @Valid @RequestBody Bakery updated) {
        return bakeryService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bakeryService.delete(id);
    }
}
