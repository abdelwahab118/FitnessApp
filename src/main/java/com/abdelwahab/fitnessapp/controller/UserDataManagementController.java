package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.requestAndResponse.UserFitnessDetailsRequestModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.requestAndResponse.UserFitnessDetailsResponseModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.userFitnessDetailsInterface.UserFitnessDetailsInterface;
import com.abdelwahab.fitnessapp.util.RequestAndResponseMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/MyFitness/User")
public class UserDataManagementController {
    private final UserFitnessDetailsInterface userFitnessDetailsInterface;
    private final String userHeaderName = "userData";

    @Autowired
    public UserDataManagementController(UserFitnessDetailsInterface userFitnessDetailsInterface) {
        this.userFitnessDetailsInterface = userFitnessDetailsInterface;
    }

    @PostMapping("/CreateFitnessProfile")
    public ResponseEntity<GlobalResponseModel> createFitnessProfile(@Validated @RequestBody UserFitnessDetailsRequestModel userFitnessDetailsRequestModel, HttpServletRequest request) {
        try {
            User userDataModel = (User) request.getAttribute(userHeaderName);
            if (userDataModel == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            UserFitnessDetailsModel mappedUserFitnessData = RequestAndResponseMapper.mapToUserFitnessDetailsModel(userFitnessDetailsRequestModel, userDataModel.getUserID());
            int insertedUserData = userFitnessDetailsInterface.addUserFitnessDetails(mappedUserFitnessData);
            if (insertedUserData >= 1) {
                return ResponseEntity.status(HttpStatus.CREATED).body(new GlobalResponseModel(201, "User Fitness Details Created Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Fitness Details", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Fitness Details", null));
        }
    }

    @PutMapping("/UpdateFitnessProfile")
    public ResponseEntity<GlobalResponseModel> updateFitnessProfile(@Validated @RequestBody UserFitnessDetailsRequestModel userFitnessDetailsRequestModel, HttpServletRequest request) {
        try {
            User userDataModel = (User) request.getAttribute(userHeaderName);
            if (userDataModel == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            UserFitnessDetailsModel mappedUserFitnessData = RequestAndResponseMapper.mapToUserFitnessDetailsModel(userFitnessDetailsRequestModel, userDataModel.getUserID());
            int affectedRows = userFitnessDetailsInterface.updateUserFitnessDetails(mappedUserFitnessData);
            if (affectedRows < 1) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update User Fitness Details", null));
            } else {
                return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Fitness Details Updated Successfully", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update User Fitness Details", null));
        }
    }

    @DeleteMapping("/DeleteFitnessProfile")
    public ResponseEntity<GlobalResponseModel> deleteFitnessProfile(HttpServletRequest request) {
        try {
            User userDataModel = (User) request.getAttribute(userHeaderName);
            if (userDataModel == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = userFitnessDetailsInterface.deleteUserFitnessDetails(userDataModel.getUserID());
            if (affectedRows >= 1) {
                return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Fitness Details Deleted Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete User Fitness Details", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete User Fitness Details", null));
        }
    }

    @GetMapping("/GetFitnessProfile")
    public ResponseEntity<GlobalResponseModel> getFitnessProfile(HttpServletRequest request) {
        try {
            User userDataModel = (User) request.getAttribute(userHeaderName);
            if (userDataModel == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            UserFitnessDetailsModel userData = userFitnessDetailsInterface.getUserFitnessDetails(userDataModel.getUserID());
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GlobalResponseModel(404, "User Does Not Have Fitness Profile", null));
            }
            UserFitnessDetailsResponseModel userDataResponse = RequestAndResponseMapper.mapToUserFitnessDetailsResponseModel(userData);
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Fitness Details Retrieved Successfully", userDataResponse));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Retrieve User Fitness Details", null));
        }
    }
}
