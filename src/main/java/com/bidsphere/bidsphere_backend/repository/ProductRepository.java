package com.bidsphere.bidsphere_backend.repository;

import com.bidsphere.bidsphere_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
