package com.example.bakeryproject.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 60, message = "Product name must be 2-60 characters")
    private String name;

    @Positive(message = "Price must be greater than 0")
    private double price;

    @ManyToOne
    @NotNull(message = "Product must belong to a bakery")
    private Bakery bakery;

    public Product() {}

    public Product(String name, double price, Bakery bakery) {
        this.name = name;
        this.price = price;
        this.bakery = bakery;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Bakery getBakery() { return bakery; }
    public void setBakery(Bakery bakery) { this.bakery = bakery; }
}
