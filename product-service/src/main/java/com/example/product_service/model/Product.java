package com.example.product_service.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "products")
public class Product {

    @Id
    private String id;

    private String name;
    private String sku;
    private String category;
    private Double basePrice;
    private Integer stock;
    private List<ProductVariant> variants;
    private List<String> addonsAvailable;
    private Boolean isAvailable;
}


