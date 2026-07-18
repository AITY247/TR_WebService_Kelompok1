package com.example.product_service.controller;

import com.example.product_service.dto.ProductRequest;
import com.example.product_service.model.Product;
import com.example.product_service.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Contoh JSON request body untuk POST/PUT:
     * {
     *   "name": "Kopi Susu",
     *   "sku": "KOPI-SUSU-001",
     *   "category": "Coffee",
     *   "basePrice": 18000.0,
     *   "stock": 120,
     *   "variants": [
     *     {"name": "Small", "extraPrice": 0.0},
     *     {"name": "Medium", "extraPrice": 5000.0}
     *   ],
     *   "addonsAvailable": ["Extra Shot", "Boba"],
     *   "isAvailable": true
     * }
     */

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody ProductRequest request) {
        return productService.create(request);
    }

    @GetMapping
    public List<Product> getAll() {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable String id) {
        return productService.getById(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable String id, @RequestBody ProductRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        productService.deleteById(id);
    }
}

