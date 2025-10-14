package com.abdelwahab.fitnessapp.models.nutritionPlanModels;

import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDate;
import java.util.UUID;

public class NutritionGoalModel {
    @Column("user_id")
    private UUID userID;
    @Column("daily_calories")
    private double dailyCalories;
    @Column("daily_carbs")
    private double dailyCarbs;
    @Column("daily_fats")
    private double fatsGrams;
    @Column("daily_proteins")
    private double proteinGrams;
    @Column("plan_start_date")
    private LocalDate startDate;
    
    @Column("plan_end_date")
    private LocalDate endDate;

    public NutritionGoalModel() {
    }

    public NutritionGoalModel(UUID userID, double dailyCalories, double dailyCarbs, double fatsGrams, double proteinGrams, LocalDate startDate, LocalDate endDate) {
        this.userID = userID;
        this.dailyCalories = dailyCalories;
        this.dailyCarbs = dailyCarbs;
        this.fatsGrams = fatsGrams;
        this.proteinGrams = proteinGrams;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }


    public double getDailyCalories() {
        return dailyCalories;
    }

    public void setDailyCalories(double dailyCalories) {
        this.dailyCalories = dailyCalories;
    }

    public double getDailyCarbs() {
        return dailyCarbs;
    }

    public void setDailyCarbs(double dailyCarbs) {
        this.dailyCarbs = dailyCarbs;
    }

    public double getFatsGrams() {
        return fatsGrams;
    }

    public void setFatsGrams(double fatsGrams) {
        this.fatsGrams = fatsGrams;
    }

    public double getProteinGrams() {
        return proteinGrams;
    }

    public void setProteinGrams(double proteinGrams) {
        this.proteinGrams = proteinGrams;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
