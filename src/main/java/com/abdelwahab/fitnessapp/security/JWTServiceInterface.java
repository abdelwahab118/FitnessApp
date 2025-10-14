package com.abdelwahab.fitnessapp.security;

import com.abdelwahab.fitnessapp.models.userModels.User;

public interface JWTServiceInterface {

    String generateToken(User user);

    User parseToken(String token);

    boolean validateToken(String token);
}
