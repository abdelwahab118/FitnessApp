package com.abdelwahab.fitnessapp.models.sleepModels;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record SleepDataRequestModel(
        @NotNull
        @NotEmpty
        SleepQuality sleepQuality,
        @NotNull
        @NotEmpty
        LocalDateTime sleepFrom,
        @NotNull
        @NotEmpty
        LocalDateTime sleepTo) {
}
