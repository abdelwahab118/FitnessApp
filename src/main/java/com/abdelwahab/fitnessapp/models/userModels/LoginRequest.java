package com.abdelwahab.fitnessapp.models.userModels;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(
        @NotBlank
        @NotEmpty
        String usernameOrEmail,
        @NotEmpty
        @NotBlank
        String password
) {
}
