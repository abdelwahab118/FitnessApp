package com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse;

import java.time.LocalDate;
import java.util.UUID;

public record NutritionGoalResponseModel(
        UUID userID,
        double dailyCalories,
        double dailyCarbs,
        double fatsGrams,
        double proteinGrams,
        LocalDate startDate,
        LocalDate endDate) {
}
