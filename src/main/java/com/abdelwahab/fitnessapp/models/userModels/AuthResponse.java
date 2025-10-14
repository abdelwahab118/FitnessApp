package com.abdelwahab.fitnessapp.models.userModels;

import jakarta.annotation.Nullable;

public record AuthResponse(
        String token,
        String status,
        @Nullable
        String error
) {
}
