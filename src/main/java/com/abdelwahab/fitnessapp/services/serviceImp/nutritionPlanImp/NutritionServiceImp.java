package com.abdelwahab.fitnessapp.services.serviceImp.nutritionPlanImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import com.abdelwahab.fitnessapp.exceptions.NutritionPlanException;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.NutritionGoalModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodAtDateModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodDataModel;
import com.abdelwahab.fitnessapp.models.nutritionPlanModels.UserFoodHistoryModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.nutritionPlanInterface.NutritionPlanInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class NutritionServiceImp implements NutritionPlanInterface {
    private final SpringDataOperations springDataOperations;

    @Autowired
    public NutritionServiceImp(SpringDataOperations springDataOperations) {
        this.springDataOperations = springDataOperations;
    }


    @Override
    public NutritionGoalModel getUserNutritionGoal(UUID userID) {
        try {
            String getNutritionGoalQuery = "select * from Table(Get_Nutrition_Goal(:userID))";
            MapSqlParameterSource queryParameters = new MapSqlParameterSource()
                    .addValue("userID", userID);
            Optional<NutritionGoalModel> nutritionGoalData = springDataOperations.querySingle(getNutritionGoalQuery, queryParameters, NutritionGoalModel.class);
            return nutritionGoalData.orElse(null);
        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Retrieve User Nutrition Goal", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int addNutritionGoal(NutritionGoalModel nutritionGoalModel) {
        try {
            String getNutritionGoalQuery = "select count(*) from Table(Get_Nutrition_Goal(:userID))";
            MapSqlParameterSource queryParameters = new MapSqlParameterSource()
                    .addValue("userID", nutritionGoalModel.getUserID());
            Optional<Integer> nutritionGoalCount = springDataOperations.querySingle(getNutritionGoalQuery, queryParameters, Integer.class);
            if (nutritionGoalCount.orElse(0) > 0) {
                throw new NutritionPlanException("User already has a nutrition goal");
            }
            String addNutritionGoalStatement =
                    "INSERT INTO My_Fitness_Nutrition (" +
                            "user_id, " +
                            "nutrition_plan_id, " +
                            "daily_calories, " +
                            "daily_carbs, " +
                            "daily_fats, " +
                            "daily_proteins, " +
                            "plan_start_date, " +
                            "plan_end_date" +
                            ") VALUES (" +
                            ":user_id, " +
                            ":nutrition_Plan_id, " +
                            ":daily_calories, " +
                            ":daily_carbs, " +
                            ":daily_fats, " +
                            ":daily_proteins, " +
                            ":Plan_Start_Date, " +
                            ":plan_end_Date" +
                            ")";

            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", nutritionGoalModel.getUserID())
                    .addValue("daily_calories", nutritionGoalModel.getDailyCalories())
                    .addValue("daily_carbs", nutritionGoalModel.getDailyCarbs())
                    .addValue("daily_fats", nutritionGoalModel.getFatsGrams())
                    .addValue("daily_proteins", nutritionGoalModel.getProteinGrams())
                    .addValue("Plan_Start_Date", nutritionGoalModel.getStartDate())
                    .addValue("plan_end_Date", nutritionGoalModel.getEndDate());
            return springDataOperations.executeCommand(addNutritionGoalStatement, parameterSource);

        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Add Nutrition Goal", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int updateNutritionGoal(NutritionGoalModel nutritionGoalModel) {
        try {
            String getNutritionGoalQuery = "select count(*) from Table(Get_Nutrition_Goal(:userID))";
            MapSqlParameterSource queryParameters = new MapSqlParameterSource()
                    .addValue("userID", nutritionGoalModel.getUserID());
            Optional<Integer> nutritionGoalCount = springDataOperations.querySingle(getNutritionGoalQuery, queryParameters, Integer.class);
            if (nutritionGoalCount.orElse(0) > 0) {
                throw new NutritionPlanException("Not Nutrition Goal Set For the user to update");
            }
            String updateNutritionGoalStatement =
                    "UPDATE My_Fitness_Nutrition SET " +
                            "nutrition_plan_id = :nutrition_Plan_id, " +
                            "daily_calories = :daily_calories, " +
                            "daily_carbs = :daily_carbs, " +
                            "daily_fats = :daily_fats, " +
                            "daily_proteins = :daily_proteins, " +
                            "plan_start_date = :Plan_Start_Date, " +
                            "plan_end_date = :plan_end_Date " +
                            "WHERE user_id = :user_id";
            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", nutritionGoalModel.getUserID())
                    .addValue("daily_calories", nutritionGoalModel.getDailyCalories())
                    .addValue("daily_carbs", nutritionGoalModel.getDailyCarbs())
                    .addValue("daily_fats", nutritionGoalModel.getFatsGrams())
                    .addValue("daily_proteins", nutritionGoalModel.getProteinGrams())
                    .addValue("Plan_Start_Date", nutritionGoalModel.getStartDate())
                    .addValue("plan_end_Date", nutritionGoalModel.getEndDate());
            return springDataOperations.executeCommand(updateNutritionGoalStatement, parameterSource);
        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Update Nutrition Goal", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int deleteNutritionGoal(UUID nutritionGoalID, UUID userID) {
        try {
            String deleteNutritionGoalStatement = "DELETE FROM My_Fitness_Nutrition WHERE user_id = :userID and nutrition_plan_id = :nutritionGoalID";
            SqlParameterSource deleteParameters = new MapSqlParameterSource()
                    .addValue("userID", userID)
                    .addValue("nutritionGoalID", nutritionGoalID);
            return springDataOperations.executeCommand(deleteNutritionGoalStatement, deleteParameters);
        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Delete Nutrition Goal", e);
        }

    }

    @Override
    public UserFoodHistoryModel getUserFoodHistory(UUID userID, LocalDateTime dateFrom, LocalDateTime dateTo) {
        try {
            String foodHistorySelectStatement = "select * from Table(Get_User_Food_History(:userID, :dateFrom, :dateTo))";
            MapSqlParameterSource queryParameters = new MapSqlParameterSource()
                    .addValue("userID", userID)
                    .addValue("dateFrom", dateFrom)
                    .addValue("dateTo", dateTo);
            List<UserFoodAtDateModel> userFoodHistory = springDataOperations.queryData(foodHistorySelectStatement, queryParameters, UserFoodAtDateModel.class);
            if (userFoodHistory.isEmpty()) {
                throw new NutritionPlanException("No Food History Found For The User");
            }
            return new UserFoodHistoryModel(userID, userFoodHistory);

        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Get User Food History", e);
        }
    }

    @Override
    public int updateUserFoodData(UserFoodDataModel userFoodAtDateModel) {
        try {

            String updateNutritionFoodStatement =
                    "UPDATE My_Fitness_Nutrition_Foods SET " +
                            "food_id = :food_id, " +
                            "food_name = :food_name, " +
                            "serving_size = :serving_size, " +
                            "calories = :calories, " +
                            "carbs = :carbs, " +
                            "fats = :fats, " +
                            "protein = :protein, " +
                            "quantity = :quantity, " +
                            "meal_type = :meal_type, " +
                            "WHERE user_id = :user_id AND nutrition_plan_id = :nutrition_plan_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", userFoodAtDateModel.getUserID())
                    .addValue("nutrition_plan_id", userFoodAtDateModel.getNutritionPlanID())
                    .addValue("food_id", userFoodAtDateModel.getFoodID())
                    .addValue("food_name", userFoodAtDateModel.getFoodName())
                    .addValue("serving_size", userFoodAtDateModel.getServingSize())
                    .addValue("calories", userFoodAtDateModel.getCalories())
                    .addValue("carbs", userFoodAtDateModel.getCarbs())
                    .addValue("fats", userFoodAtDateModel.getFats())
                    .addValue("protein", userFoodAtDateModel.getProtein())
                    .addValue("quantity", userFoodAtDateModel.getQuantity())
                    .addValue("meal_type", userFoodAtDateModel.getMealType().toString());
            return springDataOperations.executeCommand(updateNutritionFoodStatement, parameterSource);

        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Update User Food Data", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int insertUserFoodData(UserFoodDataModel userFoodAtDateModel) {
        try {
            String insertNutritionFoodStatement =
                    "INSERT INTO My_Fitness_Nutrition_Foods (" +
                            "user_id, " +
                            "nutrition_plan_id, " +
                            "food_id, " +
                            "food_name, " +
                            "serving_size, " +
                            "calories, " +
                            "carbs, " +
                            "fats, " +
                            "protein, " +
                            "quantity, " +
                            "meal_type, " +
                            "components" +
                            ") VALUES (" +
                            ":user_id, " +
                            ":nutrition_plan_id, " +
                            ":food_id, " +
                            ":food_name, " +
                            ":serving_size, " +
                            ":calories, " +
                            ":carbs, " +
                            ":fats, " +
                            ":protein, " +
                            ":quantity, " +
                            ":meal_type, " +
                            ":components" +
                            ")";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", userFoodAtDateModel.getUserID())
                    .addValue("nutrition_plan_id", userFoodAtDateModel.getNutritionPlanID())
                    .addValue("food_id", userFoodAtDateModel.getFoodID())
                    .addValue("food_name", userFoodAtDateModel.getFoodName())
                    .addValue("serving_size", userFoodAtDateModel.getServingSize())
                    .addValue("calories", userFoodAtDateModel.getCalories())
                    .addValue("carbs", userFoodAtDateModel.getCarbs())
                    .addValue("fats", userFoodAtDateModel.getFats())
                    .addValue("protein", userFoodAtDateModel.getProtein())
                    .addValue("quantity", userFoodAtDateModel.getQuantity())
                    .addValue("meal_type", userFoodAtDateModel.getMealType().toString());
            return springDataOperations.executeCommand(insertNutritionFoodStatement, parameterSource);


        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Insert User Food Data", e);
        }
    }


    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int deleteUserFoodData(UUID userFoodDataID, UUID userID) {
        try {
            String deleteStatement = "DELETE FROM My_Fitness_Nutrition_Foods WHERE user_id = :userID and food_id = :userFoodDataID";
            SqlParameterSource deleteParameters = new MapSqlParameterSource()
                    .addValue("userID", userID)
                    .addValue("userFoodDataID", userFoodDataID);
            return springDataOperations.executeCommand(deleteStatement, deleteParameters);
        } catch (Exception e) {
            throw new NutritionPlanException("Failed To Delete User Food Data", e);
        }
    }
}
