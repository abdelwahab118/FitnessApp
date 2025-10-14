package com.abdelwahab.fitnessapp.models.sleepModels;

import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public class UpdateSmartAlarm {
    @Column("user_id")
    private UUID userID;
    
    @Column("smart_alarm_id")
    private int smartAlarmID;
    
    @Column("alarm_days")
    private List<String> alarmDays;
    
    @Column("alarm_time")
    private LocalTime alarmTime;

    public UpdateSmartAlarm(UUID userID, int smartAlarmID, List<String> alarmDays, LocalTime alarmTime) {
        this.userID = userID;
        this.smartAlarmID = smartAlarmID;
        this.alarmDays = alarmDays;
        this.alarmTime = alarmTime;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public int getSmartAlarmID() {
        return smartAlarmID;
    }

    public void setSmartAlarmID(int smartAlarmID) {
        this.smartAlarmID = smartAlarmID;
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
