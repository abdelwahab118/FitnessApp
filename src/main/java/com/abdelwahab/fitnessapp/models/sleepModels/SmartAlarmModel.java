package com.abdelwahab.fitnessapp.models.sleepModels;

import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalTime;
import java.util.UUID;

public class SmartAlarmModel {
    @Column("user_id")
    private UUID userID;
    
    @Column("alarm_days")
    private String alarmDays;
    
    @Column("alarm_time")
    private LocalTime alarmTime;

    public SmartAlarmModel() {
    }

    public SmartAlarmModel(UUID userID, String alarmDays, LocalTime alarmTime) {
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

    public String getAlarmDays() {
        return alarmDays;
    }

    public void setAlarmDays(String alarmDays) {
        this.alarmDays = alarmDays;
    }

    public LocalTime getAlarmTime() {
        return alarmTime;
    }

    public void setAlarmTime(LocalTime alarmTime) {
        this.alarmTime = alarmTime;
    }
}
