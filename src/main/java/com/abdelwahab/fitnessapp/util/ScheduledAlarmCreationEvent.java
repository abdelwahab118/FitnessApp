package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

@Component
public class ScheduledAlarmCreationEvent extends ApplicationEvent {
    private final SmartAlarmModel alarmModel;
    private final User userData;

    public ScheduledAlarmCreationEvent(Object source, SmartAlarmModel alarmModel, User userData) {

        super(source);
        this.alarmModel = alarmModel;
        this.userData = userData;
    }

    public SmartAlarmModel getAlarmModel() {
        return alarmModel;
    }

    public User getUserData() {
        return userData;
    }
}
