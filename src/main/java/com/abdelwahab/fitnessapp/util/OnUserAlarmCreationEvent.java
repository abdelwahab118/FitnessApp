package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import org.springframework.context.ApplicationEvent;

public class OnUserAlarmCreationEvent extends ApplicationEvent {
    private final SmartAlarmModel smartAlarmModel;

    public OnUserAlarmCreationEvent(Object source, SmartAlarmModel alarmModel) {
        super(source);
        this.smartAlarmModel = alarmModel;
    }

    public SmartAlarmModel getSmartAlarmModel() {
        return smartAlarmModel;
    }
}
