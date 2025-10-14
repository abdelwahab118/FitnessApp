package com.abdelwahab.fitnessapp.models.userModels;

import java.util.UUID;

public record UserAuthenticatedResponse(UUID userID,String userName,String password,String email) {
}
