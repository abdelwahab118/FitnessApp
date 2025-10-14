package com.abdelwahab.fitnessapp.models.sleepModels;

import java.time.LocalDateTime;
import java.util.UUID;

public record SleepDataResponseModel(UUID userID,
                                     SleepQuality sleepQuality,
                                     LocalDateTime sleepFrom,
                                     LocalDateTime sleepTo) {
}
