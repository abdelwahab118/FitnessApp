package com.abdelwahab.fitnessapp.models.userModels;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record UserRequest(
        @NotEmpty
        @NotBlank
        String userName,
        @NotEmpty
        @NotBlank
        @Email
        String email,
        @NotEmpty
        @NotBlank
        String password
) {
}
