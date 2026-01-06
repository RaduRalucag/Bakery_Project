package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Bakery;
import com.example.bakeryproject.entity.Employee;
import com.example.bakeryproject.exception.ResourceNotFoundException;
import com.example.bakeryproject.repository.BakeryRepository;
import com.example.bakeryproject.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BakeryRepository bakeryRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, BakeryRepository bakeryRepository) {
        this.employeeRepository = employeeRepository;
        this.bakeryRepository = bakeryRepository;
    }

    @Override
    public Employee create(Employee employee, Long bakeryId) {
        Bakery bakery = bakeryRepository.findById(bakeryId)
                .orElseThrow(() -> new ResourceNotFoundException("Bakery not found: " + bakeryId));
        employee.setBakery(bakery);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));
    }

    @Override
    public List<Employee> getByBakery(Long bakeryId) {
        return employeeRepository.findAll().stream()
                .filter(e -> e.getBakery() != null && bakeryId.equals(e.getBakery().getId()))
                .toList();
    }

    @Override
    public Employee update(Long id, Employee updated) {
        Employee existing = getById(id);
        existing.setName(updated.getName());
        existing.setRole(updated.getRole());
        return employeeRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Employee existing = getById(id);
        employeeRepository.delete(existing);
    }
}
