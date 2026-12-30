package com.hcl.day33.service;

import com.hcl.day33.exception.InsufficientStockException;
import com.hcl.day33.exception.ProductNotFoundException;
import com.hcl.day33.model.Order;
import com.hcl.day33.model.Product;
import com.hcl.day33.notification.NotificationSender;
import com.hcl.day33.repository.OrderRepository;
import com.hcl.day33.repository.ProductRepository;

import java.math.BigDecimal;

public class OrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final NotificationSender notificationSender;

    public OrderService(ProductRepository productRepository,
                        OrderRepository orderRepository,
                        NotificationSender notificationSender) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.notificationSender = notificationSender;
    }

    public Order placeOrder(Long productId, String customerEmail, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        if (product.getAvailableStock() < quantity) {
            throw new InsufficientStockException("Insufficient stock");
        }

        BigDecimal total = product.getPrice().multiply(BigDecimal.valueOf(quantity));
        Order order = new Order(productId, customerEmail, quantity, total);
        Order savedOrder = orderRepository.save(order);

        notificationSender.sendOrderConfirmation(customerEmail, savedOrder.getId());
        return savedOrder;
    }
}
