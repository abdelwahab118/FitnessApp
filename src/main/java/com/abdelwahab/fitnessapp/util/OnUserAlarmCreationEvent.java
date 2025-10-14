package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

@Component
public class OnUserAlarmCreationEvent extends ApplicationEvent {
    private final SmartAlarmModel smartAlarmModel;
    private final User userData;

    public OnUserAlarmCreationEvent(Object source, SmartAlarmModel alarmModel, User userData) {
        super(source);
        this.smartAlarmModel = alarmModel;
        this.userData = userData;
    }

    public SmartAlarmModel getSmartAlarmModel() {
        return smartAlarmModel;
    }
    public User getUserData() {
        return userData;
    }
}
