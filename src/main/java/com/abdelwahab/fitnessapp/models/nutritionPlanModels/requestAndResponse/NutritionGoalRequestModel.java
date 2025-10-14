package com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse;

import jakarta.validation.constraints.Min;

import java.time.LocalDate;

public record NutritionGoalRequestModel(
        @Min(value = 1000, message = "Daily Calories must be greater than 1000 Calories")
        double dailyCalories,
        @Min(value = 100, message = "Daily Carbs must be greater than 100g Carbs")
        double dailyCarbs,
        @Min(value = 100, message = "Daily Fats must be greater than 100g Fats")
        double fatsGrams,
        @Min(value = 100, message = "Daily Protein must be greater than 100g Protein")
        double proteinGrams,
        LocalDate startDate,
        LocalDate endDate) {
}
