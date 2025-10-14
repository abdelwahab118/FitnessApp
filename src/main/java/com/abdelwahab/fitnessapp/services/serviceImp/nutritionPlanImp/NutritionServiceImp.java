package com.abdelwahab.fitnessapp.services.serviceImp.nutritionPlanImp;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.FoodNutritionDetailsModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.GlobalNutritionPlanModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.nutritionPlanInterface.NutritionPlanInterface;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NutritionServiceImp implements NutritionPlanInterface {
    @Override
    public List<GlobalNutritionPlanModel> getNutritionPlan(int nutritionPlanID) {
        return List.of();
    }

    @Override
    public int addNutritionPlan() {
        return 0;
    }

    @Override
    public int updateNutritionPlan(int nutritionPlanID, List<FoodNutritionDetailsModel> foodNutritionDetailsModelList) {
        return 0;
    }

    @Override
    public int deleteNutritionPlan(int nutritionPlanID) {
        return 0;
    }
}
