package com.ecommerce.ecommerce_backend.entity;

import jakarta.persistence.*;

@Entity                          // tells Spring Boot: "this class represents a database table"
@Table(name = "product")         // maps this class to the "product" table
public class Product {

    @Id                                              // marks this field as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto-increment, MySQL generates the ID
    private Integer id;

    private String name;
    private Double price;
    private String description;
    private String imageUrl;

    // Constructors
    public Product() {}   // Empty constructor is REQUIRED by JPA/Hibernate

    public Product(String name, Double price, String description, String imageUrl) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters — Hibernate and Spring use these to read/write field values
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}