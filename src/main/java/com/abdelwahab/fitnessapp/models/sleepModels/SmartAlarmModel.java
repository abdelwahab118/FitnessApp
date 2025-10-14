package com.abdelwahab.fitnessapp.models.sleepModels;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public class SmartAlarmModel {
    private UUID userID;
    private List<String> alarmDays;
    private LocalTime alarmTime;

    public SmartAlarmModel() {
    }

    public SmartAlarmModel(UUID userID, List<String> alarmDays, LocalTime alarmTime) {
        this.userID = userID;
        this.alarmDays = alarmDays;
        this.alarmTime = alarmTime;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public List<String> getAlarmDays() {
        return alarmDays;
    }

    public void setAlarmDays(List<String> alarmDays) {
        this.alarmDays = alarmDays;
    }

    public LocalTime getAlarmTime() {
        return alarmTime;
    }

    public void setAlarmTime(LocalTime alarmTime) {
        this.alarmTime = alarmTime;
    }
}
