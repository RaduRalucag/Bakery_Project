package com.example.bakeryproject.controller;

import com.example.bakeryproject.dto.EmployeeCreateRequest;
import com.example.bakeryproject.entity.Employee;
import com.example.bakeryproject.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public Employee create(@Valid @RequestBody EmployeeCreateRequest req) {
        Employee employee = new Employee();
        employee.setName(req.name());
        employee.setRole(req.role());
        return employeeService.create(employee, req.bakeryId());
    }

    @GetMapping
    public List<Employee> all() {
        return employeeService.getAll();
    }

    @GetMapping("/{id}")
    public Employee byId(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @GetMapping("/by-bakery/{bakeryId}")
    public List<Employee> byBakery(@PathVariable Long bakeryId) {
        return employeeService.getByBakery(bakeryId);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @Valid @RequestBody Employee updated) {
        return employeeService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.delete(id);
    }
}