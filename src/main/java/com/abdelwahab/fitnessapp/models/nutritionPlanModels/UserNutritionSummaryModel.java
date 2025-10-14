package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserNutritionSummaryModel {
    private UUID userID;
    private int nutritionPlanID;
    private LocalDateTime planDate;
    private boolean isCompleted;
}
