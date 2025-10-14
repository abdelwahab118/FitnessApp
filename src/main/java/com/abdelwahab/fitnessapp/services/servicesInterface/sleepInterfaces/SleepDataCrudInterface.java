package com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces;

import com.abdelwahab.fitnessapp.models.sleepModels.SleepDataModel;

public interface SleepDataCrudInterface {
    int addSleepData(SleepDataModel sleepData);
    int updateSleepData(int sleepID, SleepDataModel sleepData);
    int deleteSleepData(int sleepID);
    SleepDataModel getSleepData(int sleepID);
}
