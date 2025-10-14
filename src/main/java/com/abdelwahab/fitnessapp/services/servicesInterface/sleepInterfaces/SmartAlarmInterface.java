package com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;

public interface SmartAlarmInterface {
    int addSmartAlarm(SmartAlarmModel smartAlarm);
    int updateSmartAlarm(int smartAlarmID, SmartAlarmModel smartAlarm);
    int deleteSmartAlarm(int smartAlarmID);
    void disableSmartAlarm();
    void activateAlarm();
    void smartAlarmNotificationMail();
}
