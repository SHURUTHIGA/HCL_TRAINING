package com.hcl.day33.model;

import java.math.BigDecimal;

public class Product {
    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final int availableStock;

    public Product(Long id, String name, BigDecimal price, int availableStock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.availableStock = availableStock;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getAvailableStock() { return availableStock; }
}
