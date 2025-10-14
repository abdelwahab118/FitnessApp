package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import org.springframework.data.relational.core.mapping.Column;

import java.util.UUID;

public class UserFoodAtDateModel {
    @Column("food_id")
    private UUID foodID;
    
    @Column("food_name")
    private String foodName;
    
    @Column("serving_size")
    private double servingSize;
    
    @Column("calories")
    private double calories;
    
    @Column("carbs")
    private double carbs;
    
    @Column("fats")
    private double fats;
    
    @Column("protein")
    private double protein;
    
    @Column("quantity")
    private int quantity;
    
    @Column("meal_type")
    private MealType mealType;

    public UserFoodAtDateModel() {
    }

    public UserFoodAtDateModel(UUID foodID, String foodName, double servingSize, double calories, double carbs, double fats, double protein, int quantity, MealType mealType) {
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
