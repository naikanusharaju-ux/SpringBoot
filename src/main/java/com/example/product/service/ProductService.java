package com.example.product.service;

import com.example.product.dto.ProductDTO;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    ProductDTO create(ProductDTO dto);
    List<ProductDTO> findAll();
    ProductDTO findById(Integer id);
    ProductDTO update(Integer id, ProductDTO dto);
    void delete(Integer id);
    List<ProductDTO> findByMinPrice(BigDecimal minPrice);
    List<ProductDTO> findByCategory(String category);
    List<ProductDTO> findTopStock(int limit);
    List<ProductDTO> search(String keyword);
}
