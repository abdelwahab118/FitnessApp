package com.abdelwahab.fitnessapp.models.sleepModels;

import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public record SmartAlarmResponseModel(UUID userID, List<String> alarmDays, LocalTime alarmTime) {
}
