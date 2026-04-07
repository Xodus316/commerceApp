package com.commerceTool.app.controller;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:8080"})
public class ProductController {

    @GetMapping
    public List<Map<String, Object>> getAllProducts() {
        List<Map<String, Object>> products = new ArrayList<>();
        
        Map<String, Object> product1 = new HashMap<>();
        product1.put("id", 1);
        product1.put("name", "Sample Product 1");
        product1.put("price", 29.99);
        product1.put("description", "This is a sample product");
        products.add(product1);
        
        Map<String, Object> product2 = new HashMap<>();
        product2.put("id", 2);
        product2.put("name", "Sample Product 2");
        product2.put("price", 49.99);
        product2.put("description", "Another sample product");
        products.add(product2);
        
        return products;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getProductById(@PathVariable Long id) {
        Map<String, Object> product = new HashMap<>();
        product.put("id", id);
        product.put("name", "Product " + id);
        product.put("price", 29.99);
        product.put("description", "Product with ID: " + id);
        return product;
    }

    @PostMapping
    public Map<String, Object> createProduct(@RequestBody Map<String, Object> productData) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", 3);
        response.put("message", "Product created successfully");
        response.put("data", productData);
        return response;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Backend API is running");
        return response;
    }
}
