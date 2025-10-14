package com.abdelwahab.fitnessapp.models.sleepModels;

import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDateTime;
import java.util.UUID;

public class GetSleepDataModel {
    @Column("sleep_id")
    private int sleepID;
    
    @Column("user_id")
    private UUID userID;
    
    @Column("sleep_date")
    private LocalDateTime sleepDate;
    
    @Column("sleep_hours")
    private int sleepHours;
    private int sleepMinutes;
    private int sleepSeconds;

    public GetSleepDataModel() {
    }

    public GetSleepDataModel(int sleepID, UUID userID, LocalDateTime sleepDate, int sleepHours, int sleepMinutes, int sleepSeconds) {
        this.sleepID = sleepID;
        this.userID = userID;
        this.sleepDate = sleepDate;
        this.sleepHours = sleepHours;
        this.sleepMinutes = sleepMinutes;
        this.sleepSeconds = sleepSeconds;
    }

    public int getSleepID() {
        return sleepID;
    }

    public void setSleepID(int sleepID) {
        this.sleepID = sleepID;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public LocalDateTime getSleepDate() {
        return sleepDate;
    }

    public void setSleepDate(LocalDateTime sleepDate) {
        this.sleepDate = sleepDate;
    }

    public int getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(int sleepHours) {
        this.sleepHours = sleepHours;
    }

    public int getSleepMinutes() {
        return sleepMinutes;
    }

    public void setSleepMinutes(int sleepMinutes) {
        this.sleepMinutes = sleepMinutes;
    }

    public int getSleepSeconds() {
        return sleepSeconds;
    }

    public void setSleepSeconds(int sleepSeconds) {
        this.sleepSeconds = sleepSeconds;
    }
}

