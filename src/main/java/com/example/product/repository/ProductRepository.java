package com.example.product.repository;

import com.example.product.entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByPriceGreaterThanEqual(BigDecimal minPrice);
    List<Product> findByCategoryIgnoreCase(String category);
    List<Product> findByProductNameContainingIgnoreCase(String keyword);
    List<Product> findTopByOrderByQuantityDesc(Pageable pageable);
}
