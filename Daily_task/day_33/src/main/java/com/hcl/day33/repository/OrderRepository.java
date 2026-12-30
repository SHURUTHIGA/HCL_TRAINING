package com.hcl.day33.repository;

import com.hcl.day33.model.Order;

public interface OrderRepository {
    Order save(Order order);
}
