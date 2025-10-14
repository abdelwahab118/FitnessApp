package com.abdelwahab.fitnessapp.services.serviceImp.stepsImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.StepsActivityException;
import com.abdelwahab.fitnessapp.models.stepsModels.StepCountsSummaryModel;
import com.abdelwahab.fitnessapp.models.stepsModels.StepsDateTarget;
import com.abdelwahab.fitnessapp.services.servicesInterface.stepsInterfaces.UserStepsSummaryInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DailyStepsCountSummaryInterfaceImp implements UserStepsSummaryInterface {
    private final SpringDataOperations springDataOperations;

    @Autowired
    public DailyStepsCountSummaryInterfaceImp(SpringDataOperations springDataOperations) {
        this.springDataOperations = springDataOperations;
    }

    @Override
    public StepCountsSummaryModel getUserStepsSummary(UUID userID, StepsDateTarget stepsDate) {
        try {
            String getDailyCountSummary = "select * from Table(Steps_Summary(:userID,:stepsDataTarget))";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("userID", userID)
                    .addValue("stepsDataTarget", stepsDate.toString());
            List<StepCountsSummaryModel> stepsResult = springDataOperations.queryData(getDailyCountSummary, parameterSource, StepCountsSummaryModel.class);
            return stepsResult.stream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new StepsActivityException("Failed To Get Daily Steps Summary For User: " + userID, e);
        }
    }
}
