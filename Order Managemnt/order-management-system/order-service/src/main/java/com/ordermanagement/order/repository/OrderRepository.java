package com.ordermanagement.order.repository;

import com.ordermanagement.order.model.Order;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class OrderRepository {
    private final List<Order> orders = new CopyOnWriteArrayList<>();

    public Order save(Order order) {
        orders.add(order);
        return order;
    }

    public List<Order> findAll() {
        return new CopyOnWriteArrayList<>(orders);
    }

    public void update(Order order) {
        orders.removeIf(o -> o.getOrderId().equals(order.getOrderId()));
        orders.add(order);
    }
}
