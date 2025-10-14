package com.abdelwahab.fitnessapp.models.sleepModels;

import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDateTime;

public class ModifySleepData {
    @Column("sleep_id")
    private int sleepID;
    
    @Column("sleep_quality")
    private SleepQuality sleepQuality;
    
    @Column("sleep_from")
    private LocalDateTime sleepFrom;
    
    @Column("sleep_to")
    private LocalDateTime sleepTo;

    public ModifySleepData() {
    }

    public ModifySleepData(int sleepID, SleepQuality sleepQuality, LocalDateTime sleepFrom, LocalDateTime sleepTo) {
        this.sleepID = sleepID;
        this.sleepQuality = sleepQuality;
        this.sleepFrom = sleepFrom;
        this.sleepTo = sleepTo;
    }

    public int getSleepID() {
        return sleepID;
    }

    public void setSleepID(int sleepID) {
        this.sleepID = sleepID;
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
