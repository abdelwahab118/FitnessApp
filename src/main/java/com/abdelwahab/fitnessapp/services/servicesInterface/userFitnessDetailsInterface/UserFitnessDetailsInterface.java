package com.abdelwahab.fitnessapp.services.servicesInterface.userFitnessDetailsInterface;

import com.abdelwahab.fitnessapp.models.userFitnessDetailsModels.UserFitnessDetailsModel;

import java.util.UUID;

public interface UserFitnessDetailsInterface {
    UserFitnessDetailsModel addUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel);
    UserFitnessDetailsModel updateUserFitnessDetails(UserFitnessDetailsModel userFitnessDetailsModel);
    UserFitnessDetailsModel getUserFitnessDetails(UUID userFitnessDetailsID);
    void deleteUserFitnessDetails(UUID userFitnessDetailsID);

}
