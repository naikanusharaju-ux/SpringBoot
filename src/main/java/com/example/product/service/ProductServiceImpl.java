package com.example.product.service;

import com.example.product.dto.ProductDTO;
import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductDTO create(ProductDTO dto) {
        Product product = new Product();
        copyToEntity(dto, product);
        return toDto(repository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO findById(Integer id) {
        return toDto(getProduct(id));
    }

    @Override
    public ProductDTO update(Integer id, ProductDTO dto) {
        Product product = getProduct(id);
        copyToEntity(dto, product);
        return toDto(repository.save(product));
    }

    @Override
    public void delete(Integer id) {
        repository.delete(getProduct(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findByMinPrice(BigDecimal minPrice) {
        return repository.findByPriceGreaterThanEqual(minPrice).stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category).stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> findTopStock(int limit) {
        return repository.findTopByOrderByQuantityDesc(PageRequest.of(0, limit))
                .stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> search(String keyword) {
        return repository.findByProductNameContainingIgnoreCase(keyword).stream().map(this::toDto).toList();
    }

    private Product getProduct(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + id));
    }

    private void copyToEntity(ProductDTO dto, Product product) {
        product.setProductName(dto.getProductName().trim());
        product.setCategory(dto.getCategory().trim());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
    }

    private ProductDTO toDto(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        return dto;
    }
}
