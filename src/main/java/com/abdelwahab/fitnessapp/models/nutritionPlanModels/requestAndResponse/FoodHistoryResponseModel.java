package com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodAtDateModel;

import java.util.List;
import java.util.UUID;

public record FoodHistoryResponseModel(UUID userID, List<UserFoodAtDateModel> userFoodData) {
}
