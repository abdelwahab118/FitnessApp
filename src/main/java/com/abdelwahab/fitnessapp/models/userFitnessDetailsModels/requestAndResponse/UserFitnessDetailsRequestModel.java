package com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.requestAndResponse;

import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.Gender;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public record UserFitnessDetailsRequestModel(
        @NotEmpty
        @Min(value = 1, message = "Height must be greater than 0CM")
        @Max(value = 400, message = "Height Cannot Exceed 400CM")
        double height,
        @NotEmpty
        @Min(value = 1, message = "Weight must be greater than 1KG")
        @Max(value = 1000, message = "Weight Cannot Exceed 1000KG")
        double weight,
        @Min(value = 1, message = "Weight must be greater than 1KG")
        @Max(value = 1000, message = "Weight Cannot Exceed 1000KG")
        double targetWeight,
        @Min(value = 18, message = "Age must be greater than 18")
        byte age,
        @NotEmpty
        Gender gender) {
}
