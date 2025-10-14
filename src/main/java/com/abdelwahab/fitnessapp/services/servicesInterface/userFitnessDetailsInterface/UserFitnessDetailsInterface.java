package com.abdelwahab.fitnessapp.services.servicesInterface.userFitnessDetailsInterface;

import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;

import java.util.UUID;

public interface UserFitnessDetailsInterface {
    int addUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel);

    int updateUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel);

    UserFitnessDetailsModel getUserFitnessDetails(UUID userFitnessDetailsID);

    int deleteUserFitnessDetails(UUID userFitnessDetailsID);

}
