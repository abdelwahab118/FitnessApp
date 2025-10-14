package com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.models.userModels.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SmartAlarmInterface {
    int addSmartAlarm(SmartAlarmModel smartAlarm, User userData);
    int updateSmartAlarm(UUID smartAlarmID,SmartAlarmModel smartAlarm);
    int deleteSmartAlarm(UUID smartAlarmID, UUID userID);
    Optional<SmartAlarmModel> getSmartAlarm(UUID smartAlarmID, UUID userID);
    List<SmartAlarmModel> getAllSmartAlarms(UUID userID);
    void smartAlarmNotificationMail();
}
