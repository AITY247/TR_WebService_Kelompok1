package com.example.product_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    private String name;
    private String sku;
    private String category;
    private Double basePrice;
    private Integer stock;
    private List<com.example.product_service.model.ProductVariant> variants;
    private List<String> addonsAvailable;
    private Boolean isAvailable;
}

