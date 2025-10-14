package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.stepsModels.StepCountsSummaryModel;
import com.abdelwahab.fitnessapp.models.stepsModels.StepsActivityModel;
import com.abdelwahab.fitnessapp.models.stepsModels.StepsDateTarget;
import com.abdelwahab.fitnessapp.models.stepsModels.StepsRequestModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.stepsInterfaces.StepsActivityInterface;
import com.abdelwahab.fitnessapp.services.servicesInterface.stepsInterfaces.UserStepsSummaryInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/MyFitness/Steps")
public class StepsController {
    private final UserStepsSummaryInterface userStepsSummary;
    private final StepsActivityInterface stepsActivity;
    private final String userHeaderName = "userData";

    @Autowired
    public StepsController(UserStepsSummaryInterface userStepsSummary, StepsActivityInterface stepsActivity) {
        this.userStepsSummary = userStepsSummary;
        this.stepsActivity = stepsActivity;
    }

    @PostMapping("/AddSteps")
    public ResponseEntity<GlobalResponseModel> addUserSteps(@Validated @RequestBody StepsRequestModel stepsActivityModel, HttpServletRequest request) {
        User userDataModel = (User) request.getAttribute(userHeaderName);
        if (userDataModel == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new GlobalResponseModel(401, "Invalid User Data", null));
        }
        StepsActivityModel stepsActivityFullData = new StepsActivityModel(userDataModel.getUserID(), stepsActivityModel.activityType(), stepsActivityModel.steps());
        try {
            int affectedRows = stepsActivity.addStepsActivity(stepsActivityFullData);
            if (affectedRows < 1) {
                GlobalResponseModel responseModel = new GlobalResponseModel(500, "Failed To Insert User Steps", null);
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseModel);
            } else {
                GlobalResponseModel responseModel = new GlobalResponseModel(201, "User Data Inserted Successfully", null);
                return ResponseEntity.status(HttpStatus.CREATED).body(responseModel);
            }
        } catch (
                Exception e) {
            GlobalResponseModel responseModel = new GlobalResponseModel(500, "Failed To Insert User Steps", null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseModel);
        }
    }

    @GetMapping("/DailyStepsSummary")
    public ResponseEntity<GlobalResponseModel> getUserDailySteps(HttpServletRequest request, @RequestParam("Duration") StepsDateTarget duration) {
        User userDataModel = (User) request.getAttribute(userHeaderName);
        if (userDataModel == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new GlobalResponseModel(401, "Failed To Retrieve Daily Steps Data", null));
        }
        try {
            StepCountsSummaryModel stepsDailySummary = userStepsSummary.getUserStepsSummary(userDataModel.getUserID(), StepsDateTarget.valueOf(duration.toString()));
            if (stepsDailySummary == null) {
                GlobalResponseModel responseModel = new GlobalResponseModel(404, "Failed To Retrieve Data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseModel);
            }
            GlobalResponseModel responseModel = new GlobalResponseModel(200, "Daily Steps Data Retrieved Successfully", stepsDailySummary);
            return ResponseEntity.status(HttpStatus.OK).body(responseModel);
        } catch (Exception e) {
            GlobalResponseModel responseModel = new GlobalResponseModel(500, "Failed To Retrieve Data", null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseModel);
        }
    }

}
