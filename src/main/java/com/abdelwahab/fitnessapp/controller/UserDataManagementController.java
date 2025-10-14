package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.exceptions.UserRetrievalDataException;
import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsRequestModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.userFitnessDetailsInterface.UserFitnessDetailsInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/MyFitness/User")
public class UserDataManagementController {
    private final UserFitnessDetailsInterface userFitnessDetailsInterface;

    public UserDataManagementController(UserFitnessDetailsInterface userFitnessDetailsInterface) {
        this.userFitnessDetailsInterface = userFitnessDetailsInterface;
    }

    private static UserFitnessDetailsModel userFitnessDetailsModelMapper(HttpServletRequest request, UserFitnessDetailsRequestModel userFitnessDetailsRequestModel) {
        try {
            User userDataModel = (User) request.getAttribute("userData");
            if (userDataModel == null) {
                throw new UserRetrievalDataException("Failed Retrieving User Data");
            }
            UserFitnessDetailsModel userFitnessDetailsModel = new UserFitnessDetailsModel(userDataModel.getUserID(),
                    userFitnessDetailsRequestModel.height(), userFitnessDetailsRequestModel.weight(), userFitnessDetailsRequestModel.targetWeight(),
                    userFitnessDetailsRequestModel.age(), userFitnessDetailsRequestModel.gender());
            return userFitnessDetailsModel;
        } catch (Exception e) {
            throw new UserRetrievalDataException("Failed Mapping User Details", e);
        }
    }

    @PostMapping("/CreateFitnessProfile")
    public ResponseEntity<GlobalResponseModel> createFitnessProfile(@Validated @RequestBody UserFitnessDetailsRequestModel userFitnessDetailsRequestModel, HttpServletRequest request) {
        UserFitnessDetailsModel mappedUserFitnessData = new UserFitnessDetailsModel();
        try {
            mappedUserFitnessData = userFitnessDetailsModelMapper(request, userFitnessDetailsRequestModel);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Retrieve User Fitness Details", null));
        }
        try {
            UserFitnessDetailsModel insertedUserData = userFitnessDetailsInterface.addUserFitnessDetails(mappedUserFitnessData);
            return ResponseEntity.status(201).body(new GlobalResponseModel(201, "User Fitness Details Created Successfully", insertedUserData));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Create User Fitness Details", null));
        }
    }

    @PutMapping("/UpdateFitnessProfile")
    public ResponseEntity<GlobalResponseModel> updateFitnessProfile(@Validated @RequestBody UserFitnessDetailsRequestModel userFitnessDetailsRequestModel, HttpServletRequest request) {
        UserFitnessDetailsModel mappedUserFitnessData = new UserFitnessDetailsModel();
        try {
            mappedUserFitnessData = userFitnessDetailsModelMapper(request, userFitnessDetailsRequestModel);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Retrieve User Fitness Details", null));
        }
        try {

            UserFitnessDetailsModel updateUserFitnessDetails = userFitnessDetailsInterface.updateUserFitnessDetails(mappedUserFitnessData);
            return ResponseEntity.status(200).body(new GlobalResponseModel(200, "User Fitness Details Created Successfully", updateUserFitnessDetails));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Create User Fitness Details", null));
        }
    }

    @DeleteMapping("/DeleteFitnessProfile/{userID}")
    public ResponseEntity<GlobalResponseModel> deleteFitnessProfile(@PathVariable("userID") String userID, HttpServletRequest request) {
        UUID userUUID;
        try {
            userUUID = UUID.fromString(userID);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(new GlobalResponseModel(400, "Invalid User ID", null));
        }
        try {
            User user = (User) request.getAttribute("userData");
            if (!userUUID.equals(user.getUserID())) {
                return ResponseEntity.status(403).body(new GlobalResponseModel(403, "Access Denied", null));
            }
            userFitnessDetailsInterface.deleteUserFitnessDetails(userUUID);
            return ResponseEntity.status(200).body(new GlobalResponseModel(200, "User Fitness Details Deleted Successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Retrieve User Fitness Details", null));
        }
    }

    @GetMapping("/GetFitnessProfile/{userID}")
    public ResponseEntity<GlobalResponseModel> getFitnessProfile(@PathVariable("userID") String userID, HttpServletRequest request) {
        UUID userUUID;
        try {
            userUUID = UUID.fromString(userID);
        } catch (Exception e) {
            return ResponseEntity.status(400).body(new GlobalResponseModel(400, "Invalid User ID", null));
        }
        try {
            User user = (User) request.getAttribute("userData");
            if (!userUUID.equals(user.getUserID())) {
                return ResponseEntity.status(403).body(new GlobalResponseModel(403, "Access Denied", null));
            }
            UserFitnessDetailsModel userData = userFitnessDetailsInterface.getUserFitnessDetails(userUUID);
            return ResponseEntity.status(200).body(new GlobalResponseModel(200, "User Fitness Details Deleted Successfully", userData));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Retrieve User Fitness Details", null));
        }
    }
}
