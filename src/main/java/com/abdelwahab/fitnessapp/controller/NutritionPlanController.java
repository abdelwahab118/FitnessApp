package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.NutritionGoalModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodDataModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodHistoryModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.FoodHistoryResponseModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.NutritionGoalRequestModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.NutritionGoalResponseModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.requestAndResponse.UserFoodRequestDataModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.nutritionPlanInterface.NutritionPlanInterface;
import com.abdelwahab.fitnessapp.util.RequestAndResponseMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/MyFitness/NutritionPlan")
public class NutritionPlanController {
    private final NutritionPlanInterface nutritionPlanInterface;
    private final String userHeaderName = "userData";

    @Autowired
    public NutritionPlanController(NutritionPlanInterface nutritionPlanInterface) {
        this.nutritionPlanInterface = nutritionPlanInterface;
    }

    @GetMapping("/nutritionGoal")
    public ResponseEntity<GlobalResponseModel> getUserNutritionGoal(HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            NutritionGoalModel nutritionGoalData = nutritionPlanInterface.getUserNutritionGoal(userData.getUserID());
            if (nutritionGoalData == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GlobalResponseModel(404, "User Does Not Have A Nutrition Goal", null));
            } else {
                NutritionGoalResponseModel nutritionGoalResponse = RequestAndResponseMapper.mapToNutritionGoalResponseModel(nutritionGoalData);
                return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Nutrition Goal Retrieved Successfully", nutritionGoalResponse));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Retrieve User Nutrition Goal", null));
        }
    }

    @PostMapping("/nutritionGoal")
    public ResponseEntity<GlobalResponseModel> postUserNutritionGoal(HttpServletRequest request, @Validated @RequestBody NutritionGoalRequestModel nutritionGoalModel) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            NutritionGoalModel nutritionData = RequestAndResponseMapper.mapToNutritionGoalModel(nutritionGoalModel, userData.getUserID());
            int nutritionGoalData = nutritionPlanInterface.addNutritionGoal(nutritionData);
            if (nutritionGoalData == 1) {
                return ResponseEntity.status(HttpStatus.CREATED).body(new GlobalResponseModel(201, "User Nutrition Goal Created Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Nutrition Goal", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Nutrition Goal", null));
        }
    }

    @PutMapping("/nutritionGoal")
    public ResponseEntity<GlobalResponseModel> updateUserNutritionGoal(HttpServletRequest request, @Validated @RequestBody NutritionGoalRequestModel nutritionGoalModel) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            NutritionGoalModel nutritionData = RequestAndResponseMapper.mapToNutritionGoalModel(nutritionGoalModel, userData.getUserID());
            int nutritionGoalData = nutritionPlanInterface.updateNutritionGoal(nutritionData);
            if (nutritionGoalData == 1) {
                return ResponseEntity.status(HttpStatus.CREATED).body(new GlobalResponseModel(201, "User Nutrition Goal Created Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Nutrition Goal", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update User Nutrition Goal", null));
        }
    }

    @DeleteMapping("/nutritionGoal")
    public ResponseEntity<GlobalResponseModel> deleteUserNutritionGoal(HttpServletRequest request, @RequestParam UUID nutritionGoalID) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = nutritionPlanInterface.deleteNutritionGoal(nutritionGoalID, userData.getUserID());
            if (affectedRows < 1) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete User Nutrition Goal", null));
            }
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Nutrition Goal Deleted Successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete User Nutrition Goal", null));
        }
    }

    @GetMapping("/foodHistory")
    public ResponseEntity<GlobalResponseModel> getUserFoodHistory(HttpServletRequest request, @RequestParam LocalDateTime dateFrom, @RequestParam LocalDateTime dateTo) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            UserFoodHistoryModel userFoodHistory = nutritionPlanInterface.getUserFoodHistory(userData.getUserID(), dateFrom, dateTo);
            if (userFoodHistory == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GlobalResponseModel(404, "User Does Not Have Any Food History", null));
            }
            FoodHistoryResponseModel foodHistoryResponse = RequestAndResponseMapper.mapToFoodHistoryResponseModel(userFoodHistory);
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Food History Retrieved Successfully", foodHistoryResponse));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Retrieve User Food History", null));
        }
    }

    @PostMapping("/foodHistory")
    public ResponseEntity<GlobalResponseModel> postUserFoodHistory(HttpServletRequest request, @Validated @RequestBody UserFoodRequestDataModel userFoodHistoryModel) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            UserFoodDataModel userFoodMappedData = RequestAndResponseMapper.mapToFoodDataModel(userFoodHistoryModel, userData.getUserID());
            int affectedRows = nutritionPlanInterface.insertUserFoodData(userFoodMappedData);
            if (affectedRows < 1) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Food History", null));
            } else {
                return ResponseEntity.status(HttpStatus.CREATED).body(new GlobalResponseModel(201, "User Food History Created Successfully", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create User Food History", null));
        }
    }

    @PutMapping("/foodHistory")
    public ResponseEntity<GlobalResponseModel> updateUserFoodHistory(HttpServletRequest request, @Validated @RequestBody UserFoodRequestDataModel userFoodHistoryModel) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            UserFoodDataModel userFoodMappedData = RequestAndResponseMapper.mapToFoodDataModel(userFoodHistoryModel, userData.getUserID());
            int affectedRows = nutritionPlanInterface.updateUserFoodData(userFoodMappedData);
            if (affectedRows < 1) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update User Food History", null));
            } else {
                return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Food History Updated Successfully", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update User Food History", null));
        }
    }

    @DeleteMapping("/foodHistory")
    public ResponseEntity<GlobalResponseModel> deleteUserFoodHistory(HttpServletRequest request, @RequestParam UUID foodID) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = nutritionPlanInterface.deleteUserFoodData(foodID, userData.getUserID());
            if (affectedRows < 1) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete User Food History", null));
            }
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "User Food History Deleted Successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete User Food History", null));
        }
    }
}
