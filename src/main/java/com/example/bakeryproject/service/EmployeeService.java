package com.example.bakeryproject.service;

import com.example.bakeryproject.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee create(Employee employee, Long bakeryId);
    List<Employee> getAll();
    Employee getById(Long id);
    List<Employee> getByBakery(Long bakeryId);
    Employee update(Long id, Employee updated);
    void delete(Long id);
}
