package com.example.bakeryproject.service;

import com.example.bakeryproject.dto.BakeryCreateRequest;
import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.BakeryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BakeryServiceImpl implements BakeryService {

    private final BakeryRepository bakeryRepository;

    public BakeryServiceImpl(BakeryRepository bakeryRepository) {
        this.bakeryRepository = bakeryRepository;
    }

    @Override
    public Bakery create(BakeryCreateRequest request) {
        Bakery bakery = new Bakery();
        bakery.setName(request.name());
        bakery.setAddress(request.address());
        return bakeryRepository.save(bakery);
    }

    @Override
    public List<Bakery> getAll() {
        return bakeryRepository.findAll();
    }

    @Override
    public Bakery getById(Long id) {
        return bakeryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bakery not found: " + id));
    }

    @Override
    public Bakery update(Long id, Bakery updated) {
        Bakery existing = getById(id);
        existing.setName(updated.getName());
        existing.setAddress(updated.getAddress());
        return bakeryRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Bakery existing = getById(id);
        bakeryRepository.delete(existing);
    }
}
