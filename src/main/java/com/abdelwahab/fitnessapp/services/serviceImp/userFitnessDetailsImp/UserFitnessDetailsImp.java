package com.abdelwahab.fitnessapp.services.serviceImp.userFitnessDetailsImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import com.abdelwahab.fitnessapp.exceptions.UserDataManagementException;
import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.userFitnessDetailsInterface.UserFitnessDetailsInterface;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserFitnessDetailsImp implements UserFitnessDetailsInterface {

    private final SpringDataOperations springDataOperations;

    public UserFitnessDetailsImp(SpringDataOperations springDataOperations) {
        this.springDataOperations = springDataOperations;
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int addUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel) {
        try {
            Optional<UserFitnessDetailsModel> retrievedUserData = retrieveUserData(userFitnessDetailsModel.getUserID());
            if (retrievedUserData.isPresent()) {
                throw new UserDataManagementException("User with the following ID already exists");
            }
            String insertUserDataStatement = "insert into User_Fitness_Details (user_id, height, weight, gender, age, target_weight) values (:userID, :height, :weight, :gender, :age, :targetWeight)";
            SqlParameterSource insertParameters = new MapSqlParameterSource()
                    .addValue("userID", userFitnessDetailsModel.getUserID())
                    .addValue("height", userFitnessDetailsModel.getHeight())
                    .addValue("weight", userFitnessDetailsModel.getWeight())
                    .addValue("gender", userFitnessDetailsModel.getGender())
                    .addValue("age", userFitnessDetailsModel.getAge())
                    .addValue("targetWeight", userFitnessDetailsModel.getTargetWeight());
            return springDataOperations.executeCommand(insertUserDataStatement, insertParameters);
        } catch (Exception e) {
            throw new UserDataManagementException("An Error Occurred While Adding User Fitness Details", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int updateUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel) {
        try {
            String retrieveUserCountQuery = "select count(*) from User_Fitness_Details where user_id = :userID";
            SqlParameterSource countQueryParameters = new MapSqlParameterSource()
                    .addValue("userID", userFitnessDetailsModel.getUserID());
            Optional<Integer> retrievedUserData = springDataOperations.querySingle(retrieveUserCountQuery, countQueryParameters, Integer.class);
            Integer userCount = retrievedUserData.orElse(0);
            if (userCount <= 0) {
                throw new UserDataManagementException("User with the following ID does not exist, Insert User Data First");
            }
            String updateUserDataQuery = "update User_Fitness_Details set height = :height, weight = :weight, gender = :gender, age = :age, target_weight = :targetWeight where user_id = :userID";
            SqlParameterSource updateParameters = new MapSqlParameterSource()
                    .addValue("height", userFitnessDetailsModel.getHeight())
                    .addValue("weight", userFitnessDetailsModel.getWeight())
                    .addValue("gender", userFitnessDetailsModel.getGender())
                    .addValue("age", userFitnessDetailsModel.getAge())
                    .addValue("targetWeight", userFitnessDetailsModel.getTargetWeight())
                    .addValue("userID", userFitnessDetailsModel.getUserID());
            return springDataOperations.executeCommand(updateUserDataQuery, updateParameters);
        } catch (Exception e) {
            throw new UserDataManagementException("An Error Occurred While Updating User Fitness Details", e);
        }
    }

    @Override
    public UserFitnessDetailsModel getUserFitnessDetails(UUID userFitnessDetailsID) {
        try {
            return retrieveUserData(userFitnessDetailsID).orElse(null);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int deleteUserFitnessDetails(UUID userFitnessDetailsID) {
        try {
            String deleteUserDataStatement = "Delete from User_Fitness_Details where user_id = :userID";
            SqlParameterSource deleteParameters = new MapSqlParameterSource()
                    .addValue("userID", userFitnessDetailsID);
            return springDataOperations.executeCommand(deleteUserDataStatement, deleteParameters);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<UserFitnessDetailsModel> retrieveUserData(UUID userID) {
        try {
            String checkIfUserAlreadyExistQuery = "select * from User_Fitness_Details where user_id = :userID";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("userID", userID);
            return springDataOperations.querySingle(checkIfUserAlreadyExistQuery, parameterSource, UserFitnessDetailsModel.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
