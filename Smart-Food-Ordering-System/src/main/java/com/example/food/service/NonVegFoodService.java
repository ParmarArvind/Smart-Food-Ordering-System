package com.example.food.service;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Lazy;

@Component
@Lazy
public class NonVegFoodService implements FoodService {

    @Override
    public String getFoodDetails() {
        return "Non-Vegetarian Food";
    }
}