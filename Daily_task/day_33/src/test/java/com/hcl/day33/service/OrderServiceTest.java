package com.hcl.day33.service;

import com.hcl.day33.exception.InsufficientStockException;
import com.hcl.day33.exception.ProductNotFoundException;
import com.hcl.day33.model.Order;
import com.hcl.day33.model.Product;
import com.hcl.day33.notification.NotificationSender;
import com.hcl.day33.repository.OrderRepository;
import com.hcl.day33.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private NotificationSender notificationSender;

    @InjectMocks
    private OrderService orderService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(
                101L,
                "Keyboard",
                new BigDecimal("1500.00"),
                10
        );
    }

    @Test
    void shouldPlaceOrderSuccessfully() {
        // TODO 1:
        // Stub productRepository.findById(101L) to return product.
        // Stub orderRepository.save(any(Order.class)) to return a saved order
        // with ID 501L.
        // Call placeOrder(101L, "customer@example.com", 2).
        // Assert order ID, status and total amount.
        // Verify save() and sendOrderConfirmation() were each called once.
    }

    @Test
    void shouldThrowWhenProductDoesNotExist() {
        // TODO 2:
        // Stub findById(999L) to return Optional.empty().
        // Assert ProductNotFoundException.
        // Verify orderRepository.save(...) was never called.
        // Verify notificationSender.sendOrderConfirmation(...) was never called.
    }

    @Test
    void shouldThrowWhenStockIsInsufficient() {
        // TODO 3:
        // Use a product with availableStock = 1.
        // Request quantity 2.
        // Assert InsufficientStockException.
        // Verify no order was saved and no notification was sent.
    }

    @Test
    void shouldCaptureTheOrderPassedToRepository() {
        // TODO 4:
        // Stub product lookup and save.
        // Place an order for quantity 3.
        // Capture the Order argument passed to orderRepository.save().
        // Assert productId, customerEmail, quantity and totalAmount.
    }

    @Test
    void shouldPropagateRepositoryFailure() {
        // TODO 5:
        // Stub product lookup successfully.
        // Make orderRepository.save(...) throw an IllegalStateException.
        // Assert the exception is propagated.
        // Verify notification was never sent.
    }

    @Test
    void shouldPlaceOrderUsingBddMockito() {
        // TODO 6:
        // Use given(...) to stub productRepository.findById(101L).
        // Use willReturn(...) to stub orderRepository.save(...).
        // Place an order and assert the returned order.
    }
}
