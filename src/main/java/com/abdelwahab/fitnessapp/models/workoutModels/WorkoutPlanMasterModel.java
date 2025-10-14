package com.abdelwahab.fitnessapp.models.workoutModels;

import java.util.List;
import java.util.UUID;

public class WorkoutPlanMasterModel {
    private UUID workoutPlanID;
    private String workoutPlanName;
    private String workoutPlanDescription;
    private List<WorkoutsMasterModel> workoutsMasterModelList;

    public WorkoutPlanMasterModel() {
    }

    public WorkoutPlanMasterModel(UUID workoutPlanID, String workoutPlanName, String workoutPlanDescription, List<WorkoutsMasterModel> workoutsMasterModelList) {
        this.workoutPlanID = workoutPlanID;
        this.workoutPlanName = workoutPlanName;
        this.workoutPlanDescription = workoutPlanDescription;
        this.workoutsMasterModelList = workoutsMasterModelList;
    }

    public UUID getWorkoutPlanID() {
        return workoutPlanID;
    }

    public void setWorkoutPlanID(UUID workoutPlanID) {
        this.workoutPlanID = workoutPlanID;
    }

    public String getWorkoutPlanName() {
        return workoutPlanName;
    }

    public void setWorkoutPlanName(String workoutPlanName) {
        this.workoutPlanName = workoutPlanName;
    }

    public String getWorkoutPlanDescription() {
        return workoutPlanDescription;
    }

    public void setWorkoutPlanDescription(String workoutPlanDescription) {
        this.workoutPlanDescription = workoutPlanDescription;
    }

    public List<WorkoutsMasterModel> getWorkoutsMasterModelList() {
        return workoutsMasterModelList;
    }

    public void setWorkoutsMasterModelList(List<WorkoutsMasterModel> workoutsMasterModelList) {
        this.workoutsMasterModelList = workoutsMasterModelList;
    }
}
