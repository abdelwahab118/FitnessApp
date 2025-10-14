package com.abdelwahab.fitnessapp.models;

import jakarta.annotation.Nullable;

public record GlobalResponseModel(int statusCode, String message,
                                  @Nullable
                                  Object responseData) {
}
