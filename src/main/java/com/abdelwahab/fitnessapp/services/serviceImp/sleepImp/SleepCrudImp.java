package com.abdelwahab.fitnessapp.services.serviceImp.sleepImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import com.abdelwahab.fitnessapp.exceptions.SleepDataException;
import com.abdelwahab.fitnessapp.models.sleepModels.SleepDataModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SleepDataCrudInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Service
public class SleepCrudImp implements SleepDataCrudInterface {
    private final SpringDataOperations dataOperations;

    @Autowired
    public SleepCrudImp(SpringDataOperations dataOperations) {
        this.dataOperations = dataOperations;
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int addSleepData(SleepDataModel sleepData) {
        Objects.requireNonNull(sleepData, "Sleep Data are missing");
        try {
            String procedureName = "Sleep_Data_Insert";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", sleepData.getUserID())
                    .addValue("sleep_quality", sleepData.getSleepQuality().toString())
                    .addValue("sleep_from", sleepData.getSleepFrom())
                    .addValue("sleep_to", sleepData.getSleepTo());
            Map<String, Object> procedureResult = dataOperations.executeProcedure(procedureName, parameterSource);
            if (!procedureResult.containsKey("Affected_Rows")) {
                throw new SleepDataException("Invalid or missing 'Affected_Rows' output from procedure");
            }
            Object affectedRowsObj = procedureResult.get("Affected_Rows");
            if (!(affectedRowsObj instanceof Number)) {
                throw new SleepDataException("Invalid or missing 'Affected_Rows' output from procedure");
            }
            int affectedRows = ((Number) affectedRowsObj).intValue();
            if (affectedRows < 1) {
                throw new SleepDataException("No rows affected. Failed to add sleep data for user ID: " + sleepData.getUserID());
            }
            return affectedRows;

        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Adding Sleep Data", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int updateSleepData(SleepDataModel sleepData) {
        try {
            Objects.requireNonNull(sleepData, "Sleep Data are missing");
            String sleepDataUpdateCommand = "UPDATE sleep_data SET sleep_quality = :sleep_quality, sleep_from = :sleep_from, sleep_to = :sleep_to WHERE sleep_id = :sleep_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("sleep_quality", sleepData.getSleepQuality().toString())
                    .addValue("sleep_from", sleepData.getSleepFrom())
                    .addValue("sleep_to", sleepData.getSleepTo());
            return dataOperations.executeCommand(sleepDataUpdateCommand, parameterSource);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Updating Sleep Data", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int deleteSleepData(UUID sleepID, UUID userID) {
        if (sleepID == null || userID == null) {
            throw new SleepDataException("Invalid Sleep ID or User ID");
        }
        try {
            String sleepDataDeleteCommand = "DELETE FROM sleep_data WHERE sleep_id = :sleep_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("sleep_id", sleepID);
            return dataOperations.executeCommand(sleepDataDeleteCommand, parameterSource);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Deleting Sleep Data", e);
        }
    }

    @Override
    public SleepDataModel getSleepData(UUID sleepID, UUID userID) {
        try {
            if (sleepID == null || userID == null) {
                throw new SleepDataException("Invalid Sleep ID or User ID");
            }
            String sleepDataSelectCommand = "SELECT * FROM sleep_data WHERE sleep_id = :sleep_id and user_id = :user_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("sleep_id", sleepID)
                    .addValue("user_id", userID);
            List<SleepDataModel> userSleepData = dataOperations.queryData(sleepDataSelectCommand, parameterSource, SleepDataModel.class);
            return userSleepData.stream().findFirst().orElse(null);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Getting Sleep Data", e);
        }
    }
}
