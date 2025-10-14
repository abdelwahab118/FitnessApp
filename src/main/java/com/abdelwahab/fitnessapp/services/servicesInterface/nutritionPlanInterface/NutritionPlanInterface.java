package com.abdelwahab.fitnessapp.services.servicesInterface.nutritionPlanInterface;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.NutritionGoalModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodDataModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodHistoryModel;

import java.time.LocalDateTime;
import java.util.UUID;

public interface NutritionPlanInterface {
    NutritionGoalModel getUserNutritionGoal(UUID userID);

    int addNutritionGoal(NutritionGoalModel nutritionGoalModel);

    int updateNutritionGoal(NutritionGoalModel nutritionGoalModel);

    int deleteNutritionGoal(UUID nutritionGoalID,UUID userID);

    UserFoodHistoryModel getUserFoodHistory(UUID userID, LocalDateTime dateFrom, LocalDateTime dateTo);

    int insertUserFoodData(UserFoodDataModel userFoodAtDateModel);

    int updateUserFoodData(UserFoodDataModel userFoodAtDateModel);

    int deleteUserFoodData(UUID userFoodDataID, UUID userID);
}
