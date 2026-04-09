package com.restaurant.bai2.service;

import com.restaurant.bai2.model.Dish;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class DishService {

    public List<Dish> getDishes() {
        return Arrays.asList(
                new Dish(1, "Com", 250000, true),
                new Dish(2, "Thit lon", 180000, false),
                new Dish(3, "Ga luoc", 120000, true)
        );

    }
}
