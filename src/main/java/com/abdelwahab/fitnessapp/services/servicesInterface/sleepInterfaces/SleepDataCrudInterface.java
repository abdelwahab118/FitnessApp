package com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces;

import com.abdelwahab.fitnessapp.models.sleepModels.SleepDataModel;

import java.util.UUID;

public interface SleepDataCrudInterface {
    int addSleepData(SleepDataModel sleepData);
    int updateSleepData(SleepDataModel sleepData);
    int deleteSleepData(UUID sleepID, UUID userID);
    SleepDataModel getSleepData(UUID sleepID, UUID userID);
}
