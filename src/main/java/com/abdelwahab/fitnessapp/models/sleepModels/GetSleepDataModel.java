package com.abdelwahab.fitnessapp.models.sleepModels;

import java.time.LocalDateTime;
import java.util.UUID;

public class GetSleepDataModel {
    private int sleepID;
    private UUID userID;
    private LocalDateTime sleepDate;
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

