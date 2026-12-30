package com.hcl.day33.model;

import java.math.BigDecimal;

public class Order {
    private Long id;
    private final Long productId;
    private final String customerEmail;
    private final int quantity;
    private final BigDecimal totalAmount;
    private String status;

    public Order(Long productId, String customerEmail, int quantity, BigDecimal totalAmount) {
        this.productId = productId;
        this.customerEmail = customerEmail;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = "CREATED";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getProductId() { return productId; }
    public String getCustomerEmail() { return customerEmail; }
    public int getQuantity() { return quantity; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
