package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import java.util.List;
import java.util.UUID;

public class UserFoodDataModel {
    private UUID userID;
    private UUID nutritionPlanID;
    private UUID foodID;
    private String foodName;
    private double servingSize;
    private double calories;
    private double carbs;
    private double fats;
    private double protein;
    private int quantity;
    private MealType mealType;

    public UserFoodDataModel() {
    }


    public UserFoodDataModel(UUID userID, UUID nutritionPlanID, UUID foodID, String foodName, double servingSize, double calories, double carbs, double fats, double protein, int quantity, MealType mealType) {
        this.userID = userID;
        this.nutritionPlanID = nutritionPlanID;
        this.foodID = foodID;
        this.foodName = foodName;
        this.servingSize = servingSize;
        this.calories = calories;
        this.carbs = carbs;
        this.fats = fats;
        this.protein = protein;
        this.quantity = quantity;
        this.mealType = mealType;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public UUID getNutritionPlanID() {
        return nutritionPlanID;
    }

    public void setNutritionPlanID(UUID nutritionPlanID) {
        this.nutritionPlanID = nutritionPlanID;
    }

    public UUID getFoodID() {
        return foodID;
    }

    public void setFoodID(UUID foodID) {
        this.foodID = foodID;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getServingSize() {
        return servingSize;
    }

    public void setServingSize(double servingSize) {
        this.servingSize = servingSize;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public double getCarbs() {
        return carbs;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    public double getFats() {
        return fats;
    }

    public void setFats(double fats) {
        this.fats = fats;
    }

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public MealType getMealType() {
        return mealType;
    }

    public void setMealType(MealType mealType) {
        this.mealType = mealType;
    }

}
