package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import java.util.List;
import java.util.UUID;

public class UserFoodHistoryModel {
    private UUID userID;
    private List<UserFoodAtDateModel> userFoodData;

    public UserFoodHistoryModel() {
    }

    public UserFoodHistoryModel(UUID userID, List<UserFoodAtDateModel> userFoodData) {
        this.userID = userID;
        this.userFoodData = userFoodData;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public List<UserFoodAtDateModel> getUserFoodData() {
        return userFoodData;
    }

    public void setUserFoodData(List<UserFoodAtDateModel> userFoodData) {
        this.userFoodData = userFoodData;
    }
}
