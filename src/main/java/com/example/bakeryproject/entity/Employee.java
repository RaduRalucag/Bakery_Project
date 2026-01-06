package com.example.bakeryproject.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Employee name is required")
    @Size(min = 2, max = 60, message = "Employee name must be 2-60 characters")
    private String name;

    @NotBlank(message = "Role is required")
    @Size(min = 2, max = 30, message = "Role must be 2-30 characters")
    private String role;

    @ManyToOne
    @NotNull(message = "Employee must belong to a bakery")
    private Bakery bakery;

    public Employee() {}

    public Employee(String name, String role, Bakery bakery) {
        this.name = name;
        this.role = role;
        this.bakery = bakery;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Bakery getBakery() { return bakery; }
    public void setBakery(Bakery bakery) { this.bakery = bakery; }
}
