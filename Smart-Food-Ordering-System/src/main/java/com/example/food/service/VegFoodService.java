package com.example.food.service;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

@Component
@Primary
public class VegFoodService implements FoodService {

    @Override
    public String getFoodDetails() {
        return "Vegetarian Food";
    }
}