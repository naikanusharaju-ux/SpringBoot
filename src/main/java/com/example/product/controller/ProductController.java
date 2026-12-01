package com.example.product.controller;

import com.example.product.dto.ProductDTO;
import com.example.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDTO create(@Valid @RequestBody ProductDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<ProductDTO> findAll() { return service.findAll(); }

    @GetMapping("/{productId}")
    public ProductDTO findById(@PathVariable Integer productId) {
        return service.findById(productId);
    }

    @PutMapping("/{productId}")
    public ProductDTO update(@PathVariable Integer productId, @Valid @RequestBody ProductDTO dto) {
        return service.update(productId, dto);
    }

    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer productId) { service.delete(productId); }

    @GetMapping("/reports/price")
    public List<ProductDTO> byPrice(@RequestParam BigDecimal minPrice) {
        return service.findByMinPrice(minPrice);
    }

    @GetMapping("/reports/category")
    public List<ProductDTO> byCategory(@RequestParam String category) {
        return service.findByCategory(category);
    }

    @GetMapping("/reports/top-stock")
    public List<ProductDTO> topStock(@RequestParam(defaultValue = "5") int limit) {
        if (limit < 1 || limit > 100) throw new IllegalArgumentException("Limit must be between 1 and 100");
        return service.findTopStock(limit);
    }

    @GetMapping("/reports/search")
    public List<ProductDTO> search(@RequestParam String keyword) {
        return service.search(keyword);
    }
}
