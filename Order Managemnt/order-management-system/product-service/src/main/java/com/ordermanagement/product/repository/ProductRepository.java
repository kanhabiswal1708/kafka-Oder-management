package com.ordermanagement.product.repository;

import com.ordermanagement.product.model.Product;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class ProductRepository {
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    public ProductRepository() {
        // Initialize with sample data
        products.put("P001", new Product("P001", "Laptop", 10, 999.99));
        products.put("P002", new Product("P002", "Mouse", 50, 29.99));
        products.put("P003", new Product("P003", "Keyboard", 30, 79.99));
        products.put("101", new Product("101", "Product 101", 100, 49.99));
        products.put("102", new Product("102", "Product 102", 50, 99.99));
    }

    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    public Product save(Product product) {
        products.put(product.getId(), product);
        return product;
    }

    public boolean existsById(String id) {
        return products.containsKey(id);
    }
}
