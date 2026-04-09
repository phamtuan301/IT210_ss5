package com.restaurant.bai5.service;
import com.restaurant.bai5.model.OrderItem;
import com.restaurant.bai5.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class OrderService {
    @Autowired
    private OrderRepository repo;
    public List<OrderItem> getOrders() {
        return repo.getMockOrders();
    }
    public double calculateTotal(List<OrderItem> items) {
        return items.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
    }
}