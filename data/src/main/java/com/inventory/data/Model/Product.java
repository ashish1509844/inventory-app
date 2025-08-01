package com.inventory.data.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "products")  // Optional: naming the table explicitly
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private int quantity;

    @ManyToOne
    @JoinColumn(name = "warehouse_id") // Foreign key column in Product table
    private Warehouse warehouse;

    // Default constructor
    public Product() {
    }

    // Constructor with all fields
    public Product(Long id, String name, String description, int quantity, Warehouse warehouse) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.warehouse = warehouse;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }


      public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", description=" + description + ", quantity=" + quantity + ", warehouse=" + warehouse + "]";
    }
}
