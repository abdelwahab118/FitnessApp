package com.abdelwahab.fitnessapp.models.workoutModels;

import java.util.UUID;

public class UserWorkoutModel {
    private UUID userID;
    private UUID workoutID;
    private int workoutLevel;
    private int workoutDuration;
    private String workoutDescription;
    private int caloriesBurnEstimate;
    private boolean isCompleted;
    private boolean isPartOfPlan;
    private UUID workoutPlanID;

    public UserWorkoutModel() {
    }

    public UserWorkoutModel(UUID userID, UUID workoutID, int workoutLevel, int workoutDuration, String workoutDescription, int caloriesBurnEstimate, boolean isCompleted, boolean isPartOfPlan, UUID workoutPlanID) {
        this.userID = userID;
        this.workoutID = workoutID;
        this.workoutLevel = workoutLevel;
        this.workoutDuration = workoutDuration;
        this.workoutDescription = workoutDescription;
        this.caloriesBurnEstimate = caloriesBurnEstimate;
        this.isCompleted = isCompleted;
        this.isPartOfPlan = isPartOfPlan;
        this.workoutPlanID = workoutPlanID;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public UUID getWorkoutID() {
        return workoutID;
    }

    public void setWorkoutID(UUID workoutID) {
        this.workoutID = workoutID;
    }

    public int getWorkoutLevel() {
        return workoutLevel;
    }

    public void setWorkoutLevel(int workoutLevel) {
        this.workoutLevel = workoutLevel;
    }

    public int getWorkoutDuration() {
        return workoutDuration;
    }

    public void setWorkoutDuration(int workoutDuration) {
        this.workoutDuration = workoutDuration;
    }

    public String getWorkoutDescription() {
        return workoutDescription;
    }

    public void setWorkoutDescription(String workoutDescription) {
        this.workoutDescription = workoutDescription;
    }

    public int getCaloriesBurnEstimate() {
        return caloriesBurnEstimate;
    }

    public void setCaloriesBurnEstimate(int caloriesBurnEstimate) {
        this.caloriesBurnEstimate = caloriesBurnEstimate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public boolean isPartOfPlan() {
        return isPartOfPlan;
    }

    public void setPartOfPlan(boolean partOfPlan) {
        isPartOfPlan = partOfPlan;
    }

    public UUID getWorkoutPlanID() {
        return workoutPlanID;
    }

    public void setWorkoutPlanID(UUID workoutPlanID) {
        this.workoutPlanID = workoutPlanID;
    }
}
