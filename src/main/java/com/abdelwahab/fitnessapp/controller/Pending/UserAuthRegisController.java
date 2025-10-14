package com.abdelwahab.fitnessapp.controller.Pending;

import com.abdelwahab.fitnessapp.models.userModels.AuthResponse;
import com.abdelwahab.fitnessapp.services.userServices.UserServiceInterface;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/MyFitness/Auth")
public class UserAuthRegisController {
    private final UserServiceInterface userServiceInterface;

    public UserAuthRegisController(UserServiceInterface userServiceInterface) {
        this.userServiceInterface = userServiceInterface;
    }

    @PostMapping("/Register")
    public ResponseEntity<?> registerUser() {
        return null;
    }

    @PostMapping("/Login")
    public ResponseEntity<AuthResponse> loginUser() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(new AuthResponse(null, "Success", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new AuthResponse(null, "Failed", e.getMessage()));
        }
    }
}
