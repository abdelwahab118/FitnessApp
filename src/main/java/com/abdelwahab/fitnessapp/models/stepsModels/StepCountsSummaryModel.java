package com.abdelwahab.fitnessapp.models.stepsModels;

import org.springframework.data.relational.core.mapping.Column;

public class StepCountsSummaryModel {
    @Column("steps")
    private int steps;
    
    @Column("distance")
    private double distance;
    
    @Column("calories")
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



