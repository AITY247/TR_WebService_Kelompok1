package com.example.product_service.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.product_service.dto.ProductRequest;
import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product create(ProductRequest request) {
        Product product = toProduct(request);
        return productRepository.save(product);
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with id: " + id));
    }

    public Product update(String id, ProductRequest request) {
        Product existing = getById(id);

        existing.setName(request.getName());
        existing.setSku(request.getSku());
        existing.setCategory(request.getCategory());
        existing.setBasePrice(request.getBasePrice());
        existing.setStock(request.getStock());
        existing.setVariants(request.getVariants());
        existing.setAddonsAvailable(request.getAddonsAvailable());
        existing.setIsAvailable(request.getIsAvailable());

        return productRepository.save(existing);
    }

    public void deleteById(String id) {
        // Ensure existence to comply with spec
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    private Product toProduct(ProductRequest request) {
        return new Product(
                null,
                request.getName(),
                request.getSku(),
                request.getCategory(),
                request.getBasePrice(),
                request.getStock(),
                request.getVariants(),
                request.getAddonsAvailable(),
                request.getIsAvailable()
        );
    }
}

