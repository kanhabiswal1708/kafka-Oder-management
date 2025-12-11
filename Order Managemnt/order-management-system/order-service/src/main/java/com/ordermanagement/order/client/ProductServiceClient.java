package com.ordermanagement.order.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

@Component
public class ProductServiceClient {
    private static final Logger log = LoggerFactory.getLogger(ProductServiceClient.class);
    private final RestTemplate restTemplate;
    private static final String PRODUCT_SERVICE_URL = "http://localhost:8081";

    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean checkProductAvailability(String productId, int quantity) {
        try {
            String url = PRODUCT_SERVICE_URL + "/products/" + productId + "/check-availability?quantity=" + quantity;
            log.info("Calling product service: {}", url);
            Boolean response = restTemplate.postForObject(url, null, Boolean.class);
            log.info("Product availability for {} qty {}: {}", productId, quantity, response);
            return response != null && response;
        } catch (RestClientException e) {
            log.error("Failed to check product availability", e);
            throw new RuntimeException("Failed to check product availability from product-service", e);
        }
    }

    public double getProductPrice(String productId) {
        try {
            String url = PRODUCT_SERVICE_URL + "/products/" + productId;
            log.info("Calling product service: {}", url);
            ProductResponse response = restTemplate.getForObject(url, ProductResponse.class);
            double price = response != null ? response.getPrice() : 0;
            log.info("Product price for {}: {}", productId, price);
            return price;
        } catch (RestClientException e) {
            log.error("Failed to fetch product price", e);
            throw new RuntimeException("Failed to fetch product price from product-service", e);
        }
    }

    // Simple DTO to hold product response
    public static class ProductResponse {
        private String id;
        private String name;
        private int quantity;
        private double price;

        public ProductResponse() {}

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }
}
