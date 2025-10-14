package com.abdelwahab.fitnessapp.services.serviceImp.sleepImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.SleepDataException;
import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SmartAlarmInterface;
import com.abdelwahab.fitnessapp.util.XMLDataConversion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class SmartAlarmImp implements SmartAlarmInterface {

    private final SpringDataOperations springDataOperations;
    private final ApplicationEventPublisher eventPublisher;

    @Autowired
    public SmartAlarmImp(SpringDataOperations springDataOperations, ApplicationEventPublisher eventPublisher) {
        this.springDataOperations = springDataOperations;
        this.eventPublisher = eventPublisher;
    }


    @Override
    public int addSmartAlarm(SmartAlarmModel smartAlarm) {
        try {
            Objects.requireNonNull(smartAlarm, "Smart Alarm Data are missing");
            String queryAlarm = "SELECT * FROM smart_alarm WHERE user_id = :user_id and alarm_time = :alarm_time";
            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue(":user_id", smartAlarm.getUserID())
                    .addValue(":alarm_time", smartAlarm.getAlarmTime());
            List<SmartAlarmModel> alarmResult = springDataOperations.queryData(queryAlarm, parameterSource, SmartAlarmModel.class);
            if (!alarmResult.isEmpty()) {
                throw new SleepDataException("Smart Alarm with the same time already exists for user ID: " + smartAlarm.getUserID());
            }
            String daysXML = XMLDataConversion.convertObjectToXML(smartAlarm.getAlarmDays());

            String procedureName = "Smart_Alarm_Insert";
            MapSqlParameterSource parameterSourceProcedure = new MapSqlParameterSource()
                    .addValue("user_id", smartAlarm.getUserID())
                    .addValue("Alarm_Days", daysXML)
                    .addValue("alarm_time", smartAlarm.getAlarmTime());
            Map<String, Object> procedureResult = springDataOperations.executeProcedure(procedureName, parameterSourceProcedure);
            if (!procedureResult.containsKey("Affected_Rows")) {
                throw new SleepDataException("Invalid or missing 'Affected_Rows' output from procedure");
            }
            Object affectedRowsObj = procedureResult.get("Affected_Rows");
            if (!(affectedRowsObj instanceof Number)) {
                throw new SleepDataException("Invalid or missing 'Affected_Rows' output from procedure");
            }
            int affectedRows = ((Number) affectedRowsObj).intValue();
            if (affectedRows < 1) {
                throw new SleepDataException("No rows affected. Failed to add smart alarm for user ID: " + smartAlarm.getUserID());
            } else {
                eventPublisher.publishEvent(smartAlarm);
                return affectedRows;
            }

        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Adding Smart Alarm", e);
        }
    }

    @Override
    public int updateSmartAlarm(int smartAlarmID, SmartAlarmModel smartAlarm) {
        try {
            if (smartAlarmID <= 0) {
                throw new SleepDataException("Invalid Smart Alarm ID");
            }
            Objects.requireNonNull(smartAlarm, "Smart Alarm Data are missing");
            String queryAlarm = "SELECT count(*) FROM smart_alarm WHERE user_id = :user_id smart_alarm_id = :smart_alarm_id";
            SqlParameterSource queryParameters = new MapSqlParameterSource()
                    .addValue(":user_id", smartAlarm.getUserID())
                    .addValue(":smart_alarm_id", smartAlarmID);
            List<Integer> alarmResult = springDataOperations.queryData(queryAlarm, queryParameters, Integer.class);
            if (alarmResult.isEmpty() || alarmResult.getFirst() < 1) {
                throw new SleepDataException("No Smart Alarm with the Following Id Exists");
            }
            String daysXML = XMLDataConversion.convertObjectToXML(smartAlarm.getAlarmDays());
            String updateSmartAlarmQuery = "UPDATE smart_alarm SET alarm_days = :alarm_days, alarm_time = :alarm_time WHERE smart_alarm_id = :smart_alarm_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("alarm_days", daysXML)
                    .addValue("alarm_time", smartAlarm.getAlarmTime())
                    .addValue("smart_alarm_id", smartAlarmID);
            return springDataOperations.executeCommand(updateSmartAlarmQuery, parameterSource);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Updating Smart Alarm", e);
        }
    }

    @Override
    public int deleteSmartAlarm(int smartAlarmID) {
        return 0;
    }

    @Override
    public void disableSmartAlarm() {

    }

    @Override
    public void activateAlarm() {

    }

    @Override
    public void smartAlarmNotificationMail() {

    }
}
