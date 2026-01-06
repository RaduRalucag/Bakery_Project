package com.example.bakeryproject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
public class Bakery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Bakery name is required")
    @Size(min = 2, max = 60, message = "Bakery name must be 2-60 characters")
    private String name;

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 120, message = "Address must be 5-120 characters")
    private String address;

    @OneToMany(mappedBy = "bakery")
    @JsonIgnore
    private List<Employee> employees;

    @OneToMany(mappedBy = "bakery")
    @JsonIgnore
    private List<Product> products;

    public Bakery() {}

    public Bakery(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }
}
