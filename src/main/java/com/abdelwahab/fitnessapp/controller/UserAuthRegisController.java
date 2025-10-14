package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.userModels.AuthResponse;
import com.abdelwahab.fitnessapp.models.userModels.LoginRequest;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.userServiceInterfaces.UserAuthenticationAndRegInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/MyFitness/Auth")
public class UserAuthRegisController {
    private final UserAuthenticationAndRegInterface userLoginRegisterService;

    public UserAuthRegisController(UserAuthenticationAndRegInterface userLoginRegisterService) {
        this.userLoginRegisterService = userLoginRegisterService;
    }

    @PostMapping("/Register")
    public ResponseEntity<GlobalResponseModel> registerUser(@Validated @RequestBody User user) {
        try {
            userLoginRegisterService.registerUser(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new GlobalResponseModel(201, "User Registered Successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new GlobalResponseModel(500, "Failed To Register User", null));
        }
    }

    @PostMapping("/Login")
    public ResponseEntity<GlobalResponseModel> loginUser(@Validated @RequestBody LoginRequest loginRequest) {
        try {
            AuthResponse loginResponse = userLoginRegisterService.authenticateUser(loginRequest);
            if (loginResponse.token() == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, loginResponse.status(), null));
            }
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new GlobalResponseModel(200, "Login Successful", loginResponse));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new GlobalResponseModel(401, "Failed To Login", null));
        }
    }
}
