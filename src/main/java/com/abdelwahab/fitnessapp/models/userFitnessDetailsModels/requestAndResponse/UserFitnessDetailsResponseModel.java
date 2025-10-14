package com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.requestAndResponse;

import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.Gender;

import java.util.UUID;

public record UserFitnessDetailsResponseModel(UUID userID,
                                              double height,
                                              double weight,
                                              double targetWeight,
                                              byte age,
                                              Gender gender) {
}
