package com.abdelwahab.fitnessapp.models.stepsModels;

import java.time.LocalDateTime;

public record StepsRequestModel(ActivityType activityType, int steps, double distance, LocalDateTime date) {
}
