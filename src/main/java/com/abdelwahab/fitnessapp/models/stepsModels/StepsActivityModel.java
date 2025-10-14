package com.abdelwahab.fitnessapp.models.stepsModels;

import java.util.UUID;

public class StepsActivityModel {
    private UUID userID;
    private ActivityType activityType;
    private int steps;

    public StepsActivityModel() {
    }

    public StepsActivityModel(UUID userID, ActivityType activityType, int steps) {
        this.userID = userID;
        this.activityType = activityType;
        this.steps = steps;
    }


    public ActivityType getActivityType() {
        return activityType;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }
}
