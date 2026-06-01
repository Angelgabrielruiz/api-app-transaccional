package com.angelruiz.api_app_transaccional.product;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // findAll, findById, save, deleteById → vienen gratis de JpaRepository
}