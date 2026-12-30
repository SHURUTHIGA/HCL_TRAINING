package com.hcl.day33.repository;

import com.hcl.day33.model.Product;
import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(Long productId);
}
