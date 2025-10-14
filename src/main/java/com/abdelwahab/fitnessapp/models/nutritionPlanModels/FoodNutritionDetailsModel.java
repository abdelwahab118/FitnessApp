package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import java.util.UUID;

public class FoodNutritionDetailsModel {
    private UUID foodID;
    private MealType mealType;
    private String foodName;
    private int calories;
    private String foodImage;
    private int servingSize;

    public FoodNutritionDetailsModel() {
    }

    public FoodNutritionDetailsModel(UUID foodID, MealType mealType, String foodName, int calories, String foodImage, int servingSize) {
        this.foodID = foodID;
        this.mealType = mealType;
        this.foodName = foodName;
        this.calories = calories;
        this.foodImage = foodImage;
        this.servingSize = servingSize;
    }

    public UUID getFoodID() {
        return foodID;
    }

    public void setFoodID(UUID foodID) {
        this.foodID = foodID;
    }

    public MealType getMealType() {
        return mealType;
    }

    public void setMealType(MealType mealType) {
        this.mealType = mealType;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public String getFoodImage() {
        return foodImage;
    }

    public void setFoodImage(String foodImage) {
        this.foodImage = foodImage;
    }

    public int getServingSize() {
        return servingSize;
    }

    public void setServingSize(int servingSize) {
        this.servingSize = servingSize;
    }
}
