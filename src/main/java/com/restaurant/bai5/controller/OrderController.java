package com.restaurant.bai5.controller;

import com.restaurant.bai5.model.OrderItem;
import com.restaurant.bai5.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class OrderController {

    @Autowired
    private OrderService service;

    @GetMapping("/bai5/order")
    public String viewOrder(Model model) {

        List<OrderItem> items = service.getOrders();

        if (items == null || items.isEmpty()) {
            model.addAttribute("error", "Chưa có đơn hàng!");
            return "order-page";
        }

        double total = service.calculateTotal(items);

        model.addAttribute("items", items);
        model.addAttribute("total", total);

        return "order-page";
    }
}