package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import java.util.UUID;

public class MealSummaryModel {
    private UUID userID;
    private double calories;
    private double targetCalories;

    public MealSummaryModel() {
    }

    public MealSummaryModel(UUID userID, double calories, double targetCalories) {
        this.userID = userID;
        this.calories = calories;
        this.targetCalories = targetCalories;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {

    }

    public double getTargetCalories() {
        return targetCalories;
    }

    public void setTargetCalories(double targetCalories) {
        this.targetCalories = targetCalories;
    }
}
