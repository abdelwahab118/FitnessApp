package com.abdelwahab.fitnessapp.services.userServices;

import com.abdelwahab.fitnessapp.models.userModels.User;

import java.util.Optional;
import java.util.UUID;

public interface UserServiceInterface {
    void registerUser(User user, String encodedPassword);

    Optional<User> getUserByEmailOrUsername(String emailOrUsername);

    boolean isUsernameExist(String Username);

    boolean isEmailExist(String email);

    Optional<User> findById(UUID id);

    Optional<String> getPasswordByUserName(String userName);
}
