package com.abdelwahab.fitnessapp.services.serviceImp.genericImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.userFitnessDetailsInterface.UserFitnessDetailsInterface;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserFitnessDetailsImp implements UserFitnessDetailsInterface {

    private final SpringDataOperations springDataOperations;

    public UserFitnessDetailsImp(SpringDataOperations springDataOperations) {
        this.springDataOperations = springDataOperations;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public UserFitnessDetailsModel addUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel) {
        try {
            List<UserFitnessDetailsModel> retrievedUserData = retrieveUserData(userFitnessDetailsModel.getUserID());
            if (!retrievedUserData.isEmpty()) {
                throw new RuntimeException("User with the following ID already exists");
            }
            String insertUserDataStatement = "insert into User_Fitness_Details (user_id, height, weight, gender, age, target_weight) values (:userID, :height, :weight, :gender, :age, :targetWeight)";
            SqlParameterSource insertParameters = new MapSqlParameterSource()
                    .addValue("userID", userFitnessDetailsModel.getUserID())
                    .addValue("height", userFitnessDetailsModel.getHeight())
                    .addValue("weight", userFitnessDetailsModel.getWeight())
                    .addValue("gender", userFitnessDetailsModel.getGender())
                    .addValue("age", userFitnessDetailsModel.getAge())
                    .addValue("targetWeight", userFitnessDetailsModel.getTargetWeight());
            springDataOperations.executeCommand(insertUserDataStatement, insertParameters);
            List<UserFitnessDetailsModel> insertedUserData = retrieveUserData(userFitnessDetailsModel.getUserID());
            return insertedUserData.stream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public UserFitnessDetailsModel updateUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel) {
        try {
            String retrieveUserCountQuery = "select count(*) from User_Fitness_Details where user_id = :userID";
            SqlParameterSource countQueryParameters = new MapSqlParameterSource()
                    .addValue("userID", userFitnessDetailsModel.getUserID());
            List<Integer> retrievedUserData = springDataOperations.queryData(retrieveUserCountQuery, countQueryParameters, Integer.class);
            if (retrievedUserData.stream().findFirst().orElse(0) < 1) {
                throw new RuntimeException("User with the following ID does not exist, Insert User Data First");
            }

            String updateUserDataQuery = "update User_Fitness_Details set height = :height, weight = :weight, gender = :gender, age = :age, target_weight = :targetWeight where user_id = :userID";
            SqlParameterSource updateParameters = new MapSqlParameterSource()
                    .addValue("height", userFitnessDetailsModel.getHeight())
                    .addValue("weight", userFitnessDetailsModel.getWeight())
                    .addValue("gender", userFitnessDetailsModel.getGender())
                    .addValue("age", userFitnessDetailsModel.getAge())
                    .addValue("targetWeight", userFitnessDetailsModel.getTargetWeight())
                    .addValue("userID", userFitnessDetailsModel.getUserID());
            springDataOperations.executeCommand(updateUserDataQuery, updateParameters);
            List<UserFitnessDetailsModel> updatedUserData = retrieveUserData(userFitnessDetailsModel.getUserID());
            return updatedUserData.stream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public UserFitnessDetailsModel getUserFitnessDetails(UUID userFitnessDetailsID) {
        try {
            return retrieveUserData(userFitnessDetailsID).stream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public void deleteUserFitnessDetails(UUID userFitnessDetailsID) {
        try {
            String deleteUserDataStatement = "Delete from User_Fitness_Details where user_id = :userID";
            SqlParameterSource deleteParameters = new MapSqlParameterSource()
                    .addValue("userID", userFitnessDetailsID);
            springDataOperations.executeCommand(deleteUserDataStatement, deleteParameters);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private List<UserFitnessDetailsModel> retrieveUserData(UUID userID) {
        try {
            String checkIfUserAlreadyExistQuery = "select * from User_Fitness_Details where user_id = :userID";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("userID", userID);
            List<UserFitnessDetailsModel> retrievedUserData = springDataOperations.queryData(checkIfUserAlreadyExistQuery, parameterSource, UserFitnessDetailsModel.class);
            return retrievedUserData;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
