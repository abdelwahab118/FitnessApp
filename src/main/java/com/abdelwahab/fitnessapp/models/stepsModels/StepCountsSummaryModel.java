package com.abdelwahab.fitnessapp.models.stepsModels;

public class StepCountsSummaryModel {
    private int steps;
    private double distance;
    private double calories;

    public StepCountsSummaryModel(int steps, double distance, double calories) {
        this.steps = steps;
        this.distance = distance;
        this.calories = calories;
    }

    public StepCountsSummaryModel() {
    }

    public int getSteps() {
        return steps;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }
}



