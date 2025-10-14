package com.abdelwahab.fitnessapp.services.servicesInterface.nutritionPlanInterface;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.FoodNutritionDetailsModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.GlobalNutritionPlanModel;

import java.util.List;

public interface NutritionPlanInterface {
    public List<GlobalNutritionPlanModel> getNutritionPlan(int nutritionPlanID);
    public int addNutritionPlan();
    public int updateNutritionPlan(int nutritionPlanID, List<FoodNutritionDetailsModel> foodNutritionDetailsModelList);
    public int deleteNutritionPlan(int nutritionPlanID);
}
