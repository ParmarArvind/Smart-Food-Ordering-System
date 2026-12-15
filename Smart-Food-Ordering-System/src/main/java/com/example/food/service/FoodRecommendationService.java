package com.example.food.service;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;

@Component
public class FoodRecommendationService {

    private final FoodService foodService;

    public FoodRecommendationService(
            @Lazy @Qualifier("nonVegFoodService") FoodService foodService) {

        this.foodService = foodService;
    }

    public String getRecommendation() {
        return foodService.getFoodDetails();
    }
}