package com.abdelwahab.fitnessapp.services.servicesInterface.userServiceInterfaces;


import com.abdelwahab.fitnessapp.models.userModels.AuthResponse;
import com.abdelwahab.fitnessapp.models.userModels.LoginRequest;
import com.abdelwahab.fitnessapp.models.userModels.User;

public interface UserAuthenticationAndRegInterface {
    void registerUser(User user);
    AuthResponse authenticateUser(LoginRequest loginRequest);
}
