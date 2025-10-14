package com.abdelwahab.fitnessapp.models.userFitnessDetailsModels;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.relational.core.mapping.Column;

import java.util.UUID;

public class UserFitnessDetailsModel {
    @NotBlank
    @NotEmpty
    @NotNull
    @Column("user_id")
    private UUID userID;
    
    @Column("height")
    private double height;
    
    @Column("weight")
    private double weight;
    
    @Column("target_weight")
    private double targetWeight;
    
    @Column("age")
    private byte age;
    
    @Column("gender")
    private Gender gender;

    public UserFitnessDetailsModel() {
    }

    public UserFitnessDetailsModel(UUID userID, double height, double weight, double targetWeight, byte age, Gender gender) {
        this.userID = userID;
        this.height = height;
        this.weight = weight;
        this.targetWeight = targetWeight;
        this.age = age;
        this.gender = gender;

    }


    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public byte getAge() {
        return age;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public double getTargetWeight() {
        return targetWeight;
    }

    public void setTargetWeight(double targetWeight) {
        this.targetWeight = targetWeight;
    }
}
