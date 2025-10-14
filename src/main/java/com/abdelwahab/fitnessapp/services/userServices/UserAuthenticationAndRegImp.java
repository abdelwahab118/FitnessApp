package com.abdelwahab.fitnessapp.services.userServices;

import com.abdelwahab.fitnessapp.models.userModels.AuthResponse;
import com.abdelwahab.fitnessapp.models.userModels.LoginRequest;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.util.onUserRegistrationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserAuthenticationAndRegImp implements UserAuthenticationAndRegInterface {

    private final UserServiceInterface userServiceInterface;
    private final PasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher applicationEventPublisher;

    public UserAuthenticationAndRegImp(UserServiceInterface userServiceInterface, PasswordEncoder passwordEncoder, ApplicationEventPublisher applicationEventPublisher) {
        this.userServiceInterface = userServiceInterface;
        this.passwordEncoder = passwordEncoder;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void registerUser(User user) {
        if (userServiceInterface.isUsernameExist(user.getUserName())) {
            throw new IllegalArgumentException("Username already exist");
        }
        if (userServiceInterface.isEmailExist(user.getEmail())) {
            throw new IllegalArgumentException("Email already exist");
        }
        try {
            userServiceInterface.registerUser(user, passwordEncoder.encode(user.getPassword()));
            applicationEventPublisher.publishEvent(new onUserRegistrationEvent(this, user));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AuthResponse authenticateUser(LoginRequest loginRequest) {
        return null;
    }
}
