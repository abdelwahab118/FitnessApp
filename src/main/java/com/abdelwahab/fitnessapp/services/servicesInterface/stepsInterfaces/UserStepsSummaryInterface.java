package com.abdelwahab.fitnessapp.services.servicesInterface.stepsInterfaces;

import com.abdelwahab.fitnessapp.models.stepsModels.StepCountsSummaryModel;
import com.abdelwahab.fitnessapp.models.stepsModels.StepsDateTarget;

import java.util.UUID;

public interface UserStepsSummaryInterface {
    public StepCountsSummaryModel getUserStepsSummary(UUID userID, StepsDateTarget stepsDate);
}
