package com.restaurant.bai1.service;
import com.restaurant.bai1.modal.Dish;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishService {
    public List<Dish> getAllDishes() {
        return List.of(
                new Dish("Phở", 1, 50000, true),
                new Dish("Bún chả", 2, 60000, true),
                new Dish("Cơm tấm", 3, 40000, false)
        );


    }
}
