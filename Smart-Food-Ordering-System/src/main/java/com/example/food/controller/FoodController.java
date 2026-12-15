package com.example.food.controller;

import com.example.food.service.*;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Qualifier;

@RestController
public class FoodController {

    private final FoodService defaultFoodService;
    private final FoodService vegFoodService;
    private final FoodService nonVegFoodService;
    private final FoodRecommendationService recommendationService;

    public FoodController(
            FoodService defaultFoodService,
            @Qualifier("vegFoodService") FoodService vegFoodService,
            @Qualifier("nonVegFoodService") FoodService nonVegFoodService,
            FoodRecommendationService recommendationService) {

        this.defaultFoodService = defaultFoodService;
        this.vegFoodService = vegFoodService;
        this.nonVegFoodService = nonVegFoodService;
        this.recommendationService = recommendationService;
    }

    @GetMapping("/food/default")
    public String defaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    @GetMapping("/food/veg")
    public String vegFood() {
        return vegFoodService.getFoodDetails();
    }

    @GetMapping("/food/nonveg")
    public String nonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    @GetMapping("/food/recommendation")
    public String recommendation() {
        return recommendationService.getRecommendation();
    }
}