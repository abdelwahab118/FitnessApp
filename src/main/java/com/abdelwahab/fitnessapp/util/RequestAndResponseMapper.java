package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.nutritionPlanModels.NutritionGoalModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodDataModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodHistoryModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.FoodHistoryResponseModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.NutritionGoalRequestModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.NutritionGoalResponseModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.UserFoodRequestDataModel;
import com.abdelwahab.fitnessapp.models.sleepModels.*;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.requestAndResponse.UserFitnessDetailsRequestModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.requestAndResponse.UserFitnessDetailsResponseModel;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;
import java.util.UUID;

public class RequestAndResponseMapper {
    public static NutritionGoalResponseModel mapToNutritionGoalResponseModel(NutritionGoalModel nutritionGoalModel) {
        return new NutritionGoalResponseModel(nutritionGoalModel.getUserID(), nutritionGoalModel.getDailyCalories(),
                nutritionGoalModel.getDailyCarbs(), nutritionGoalModel.getFatsGrams(),
                nutritionGoalModel.getProteinGrams(), nutritionGoalModel.getStartDate(),
                nutritionGoalModel.getEndDate());
    }

    public static NutritionGoalModel mapToNutritionGoalModel(NutritionGoalRequestModel nutritionRequestModel, UUID userID) {
        return new NutritionGoalModel(userID, nutritionRequestModel.dailyCalories(), nutritionRequestModel.dailyCarbs(),
                nutritionRequestModel.fatsGrams(), nutritionRequestModel.proteinGrams(),
                nutritionRequestModel.startDate(), nutritionRequestModel.endDate());
    }

    public static FoodHistoryResponseModel mapToFoodHistoryResponseModel(UserFoodHistoryModel foodHistoryModel) {
        return new FoodHistoryResponseModel(foodHistoryModel.getUserID(), foodHistoryModel.getUserFoodData());
    }

    public static UserFoodDataModel mapToFoodDataModel(UserFoodRequestDataModel userFoodRequestDataModel, UUID userID) {
        return new UserFoodDataModel(userID, null, null, userFoodRequestDataModel.foodName(),
                userFoodRequestDataModel.servingSize(), userFoodRequestDataModel.calories(),
                userFoodRequestDataModel.carbs(), userFoodRequestDataModel.fats(), userFoodRequestDataModel.protein(),
                userFoodRequestDataModel.quantity(), userFoodRequestDataModel.mealType());
    }

    public static UserFitnessDetailsModel mapToUserFitnessDetailsModel(UserFitnessDetailsRequestModel requestModel, UUID userID) {
        return new UserFitnessDetailsModel(userID, requestModel.height(), requestModel.weight(), requestModel.targetWeight(),
                requestModel.age(), requestModel.gender());
    }

    public static UserFitnessDetailsResponseModel mapToUserFitnessDetailsResponseModel(UserFitnessDetailsModel model) {
        return new UserFitnessDetailsResponseModel(model.getUserID(), model.getHeight(), model.getWeight(),
                model.getTargetWeight(), model.getAge(), model.getGender());
    }

    public static SleepDataResponseModel mapToSleepDataResponseModel(SleepDataModel sleepDataModel) {
        return new SleepDataResponseModel(sleepDataModel.getUserID(), sleepDataModel.getSleepQuality(), sleepDataModel.getSleepFrom(), sleepDataModel.getSleepTo());
    }

    public static SmartAlarmResponseModel mapSmartAlarmResponse(SmartAlarmModel responseModel) {
        try {
            List<String> alarmDays = XMLDataConversion.converXMLToObject(responseModel.getAlarmDays(), new TypeReference<>() {
            });
            return new SmartAlarmResponseModel(responseModel.getUserID(), alarmDays, responseModel.getAlarmTime());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static SmartAlarmModel mapSmartAlarmRequest(SmartAlarmRequestModel requestModel, UUID userID) {
        try {
            String alarmDaysXML = XMLDataConversion.convertObjectToXML(requestModel.smartAlarmDays());
            return new SmartAlarmModel(userID, alarmDaysXML, requestModel.smartAlarmTime());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
