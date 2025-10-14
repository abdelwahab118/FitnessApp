package com.abdelwahab.fitnessapp.services.serviceImp.stepsImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import com.abdelwahab.fitnessapp.exceptions.StepsActivityException;
import com.abdelwahab.fitnessapp.models.stepsModels.StepsActivityModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.stepsInterfaces.StepsActivityInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Objects;

@Service
public class StepsActivityImp implements StepsActivityInterface {
    private final SpringDataOperations springDataOperations;

    @Autowired
    public StepsActivityImp(SpringDataOperations springDataOperations) {
        this.springDataOperations = springDataOperations;
    }


    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int addStepsActivity(StepsActivityModel activityType) {
        Objects.requireNonNull(activityType, "Activity Data are missing");
        Objects.requireNonNull(activityType.getUserID(), "User ID is missing");
        try {
            String procedureName = "Track_User_Steps";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", activityType.getUserID())
                    .addValue("Activity_Type", activityType.getActivityType().toString())
                    .addValue("Steps", activityType.getSteps());
            Map<String, Object> procedureResult = springDataOperations.executeProcedure(procedureName, parameterSource);
            if (!procedureResult.containsKey("Affected_Rows")) {
                throw new StepsActivityException("Invalid or missing 'Affected_Rows' output from procedure");
            }
            Object affectedRowsObj = procedureResult.get("Affected_Rows");
            if (!(affectedRowsObj instanceof Number)) {
                throw new StepsActivityException("Invalid or missing 'Affected_Rows' output from procedure");
            }
            int affectedRows = ((Number) affectedRowsObj).intValue();
            if (affectedRows < 1) {
                throw new StepsActivityException("No rows affected. Failed to add steps activity for user ID: " + activityType.getUserID());
            }
            return affectedRows;
        } catch (Exception e) {
            throw new StepsActivityException("Failed To Add Steps Activity, to User", e);
        }
    }
}
