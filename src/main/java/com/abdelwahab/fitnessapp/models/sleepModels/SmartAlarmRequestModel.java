package com.abdelwahab.fitnessapp.models.sleepModels;

import jakarta.validation.constraints.NotEmpty;

import java.time.LocalTime;
import java.util.List;

public record SmartAlarmRequestModel(
        @NotEmpty
        List<String> smartAlarmDays,
        @NotEmpty
        LocalTime smartAlarmTime) {
}
