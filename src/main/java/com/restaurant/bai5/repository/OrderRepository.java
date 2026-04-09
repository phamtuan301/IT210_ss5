package com.restaurant.bai5.repository;

import com.restaurant.bai5.model.OrderItem;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class OrderRepository {

    public List<OrderItem> getMockOrders() {
        return Arrays.asList(
                new OrderItem("Cơm gà", 50000, 2),
                new OrderItem("Trà đào", 30000, 1)
        );
    }
}