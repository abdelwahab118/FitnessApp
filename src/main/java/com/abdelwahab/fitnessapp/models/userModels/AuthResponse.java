package com.abdelwahab.fitnessapp.models.userModels;


public record AuthResponse(
        String token,
        String status
) {
}
