package com.ordermanagement.product.service;

import com.ordermanagement.product.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {

    // In-memory storage for products
    private final Map<String, Product> productMap = new HashMap<>();

    public Optional<Product> getProduct(String id) {
        return Optional.ofNullable(productMap.get(id));
    }

    public Product updateQuantity(String id, int newQuantity) {
        Product product = productMap.get(id);
        if (product == null) {
            throw new IllegalArgumentException("Product not found: " + id);
        }
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        product.setQuantity(newQuantity);
        return product;
    }

    public boolean isProductAvailable(String productId, int requestedQuantity) {
        Product product = productMap.get(productId);
        return product != null && product.getQuantity() >= requestedQuantity;
    }

    public void decrementStock(String productId, int quantity) {
        Product product = productMap.get(productId);
        if (product == null) {
            throw new IllegalArgumentException("Product not found: " + productId);
        }
        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient stock for product: " + productId);
        }
        product.setQuantity(product.getQuantity() - quantity);
    }

    public Product addProduct(Product product) {
        // Assign a random ID if not already set
        if (product.getId() == null || product.getId().isEmpty()) {
            product.setId(UUID.randomUUID().toString());
        }
        productMap.put(product.getId(), product);
        return product;
    }
}
