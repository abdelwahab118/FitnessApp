package com.abdelwahab.fitnessapp.services.serviceImp.userServiceImp;

import com.abdelwahab.fitnessapp.models.userModels.AuthResponse;
import com.abdelwahab.fitnessapp.models.userModels.LoginRequest;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.security.JWTServiceInterface;
import com.abdelwahab.fitnessapp.services.servicesInterface.userServiceInterfaces.UserAuthenticationAndRegInterface;
import com.abdelwahab.fitnessapp.services.servicesInterface.userServiceInterfaces.UserServiceInterface;
import com.abdelwahab.fitnessapp.util.onUserRegistrationEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserAuthenticationAndRegImp implements UserAuthenticationAndRegInterface {

    private final UserServiceInterface userServiceInterface;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final AuthenticationManager authenticationManager;
    private final JWTServiceInterface jwtService;
    private final PasswordEncoder passwordEncoder;

    public UserAuthenticationAndRegImp(UserServiceInterface userServiceInterface, PasswordEncoder passwordEncoder, ApplicationEventPublisher applicationEventPublisher, AuthenticationManager authenticationManager, JWTServiceInterface jwtService) {
        this.userServiceInterface = userServiceInterface;
        this.applicationEventPublisher = applicationEventPublisher;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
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
        try {
            Optional<User> userData = userServiceInterface.getUserByEmailOrUsername(loginRequest.usernameOrEmail());
            if (userData.isEmpty()) {
                return new AuthResponse(null, "Invalid username or email or Password");
            }
            boolean isValidCredentials = userServiceInterface.isValidCredentials(loginRequest.usernameOrEmail(), loginRequest.password());
            if (!isValidCredentials) {
                return new AuthResponse(null, "Invalid username or email or Password");
            }
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.usernameOrEmail(), loginRequest.password()));
            String token = jwtService.generateToken(userData.get());
            User user = userData.get();
            return new AuthResponse(token, "Success");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
