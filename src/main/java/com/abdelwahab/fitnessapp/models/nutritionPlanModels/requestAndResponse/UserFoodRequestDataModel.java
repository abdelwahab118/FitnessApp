package com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.MealType;
import jakarta.annotation.Nullable;

import java.util.UUID;

public record UserFoodRequestDataModel(
        @Nullable
        UUID nutritionPlanID,
        @Nullable
        UUID foodID,
        String foodName,
        double servingSize,
        double calories,
        double carbs,
        double fats,
        double protein,
        int quantity,
        MealType mealType) {
}
