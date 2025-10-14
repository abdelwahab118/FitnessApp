package com.abdelwahab.fitnessapp.models.sleepModels;

import java.time.LocalDateTime;
import java.util.UUID;

public class SleepDataModel {
    private UUID userID;
    private SleepQuality sleepQuality;
    private LocalDateTime sleepFrom;
    private LocalDateTime sleepTo;

    public SleepDataModel() {
    }

    public SleepDataModel(UUID userID, SleepQuality sleepQuality, LocalDateTime sleepFrom, LocalDateTime sleepTo) {
        this.userID = userID;
        this.sleepQuality = sleepQuality;
        this.sleepFrom = sleepFrom;
        this.sleepTo = sleepTo;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public SleepQuality getSleepQuality() {
        return sleepQuality;
    }

    public void setSleepQuality(SleepQuality sleepQuality) {
        this.sleepQuality = sleepQuality;
    }

    public LocalDateTime getSleepFrom() {
        return sleepFrom;
    }

    public void setSleepFrom(LocalDateTime sleepFrom) {
        this.sleepFrom = sleepFrom;
    }

    public LocalDateTime getSleepTo() {
        return sleepTo;
    }

    public void setSleepTo(LocalDateTime sleepTo) {
        this.sleepTo = sleepTo;
    }
}
