package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import java.util.List;
import java.util.UUID;

public class GlobalNutritionPlanModel {
    private UUID nutritionPlanID;
    private String nutritionPlanName;
    private String nutritionPlanDescription;
    private List<FoodNutritionDetailsModel> foodNutritionDetailsModelList;

    public GlobalNutritionPlanModel() {
    }

    public GlobalNutritionPlanModel(UUID nutritionPlanID, String nutritionPlanName, String nutritionPlanDescription, List<FoodNutritionDetailsModel> foodNutritionDetailsModelList) {
        this.nutritionPlanID = nutritionPlanID;
        this.nutritionPlanName = nutritionPlanName;
        this.nutritionPlanDescription = nutritionPlanDescription;
        this.foodNutritionDetailsModelList = foodNutritionDetailsModelList;
    }


    public UUID getNutritionPlanID() {
        return nutritionPlanID;
    }

    public void setNutritionPlanID(UUID nutritionPlanID) {
        this.nutritionPlanID = nutritionPlanID;
    }

    public String getNutritionPlanName() {
        return nutritionPlanName;
    }

    public void setNutritionPlanName(String nutritionPlanName) {
        this.nutritionPlanName = nutritionPlanName;
    }

    public String getNutritionPlanDescription() {
        return nutritionPlanDescription;
    }

    public void setNutritionPlanDescription(String nutritionPlanDescription) {
        this.nutritionPlanDescription = nutritionPlanDescription;
    }

    public List<FoodNutritionDetailsModel> getFoodNutritionDetailsModelList() {
        return foodNutritionDetailsModelList;
    }

    public void setFoodNutritionDetailsModelList(List<FoodNutritionDetailsModel> foodNutritionDetailsModelList) {
        this.foodNutritionDetailsModelList = foodNutritionDetailsModelList;
    }
}
