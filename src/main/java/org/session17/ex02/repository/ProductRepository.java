package org.session17.ex02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.session17.ex02.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

