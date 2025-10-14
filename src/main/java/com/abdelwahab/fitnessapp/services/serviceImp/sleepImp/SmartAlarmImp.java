package com.abdelwahab.fitnessapp.services.serviceImp.sleepImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import com.abdelwahab.fitnessapp.exceptions.SleepDataException;
import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SmartAlarmInterface;
import com.abdelwahab.fitnessapp.util.OnUserAlarmCreationEvent;
import com.abdelwahab.fitnessapp.util.ScheduledAlarmCreationEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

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
    @Transactional(rollbackFor = DataOperationException.class)
    public int addSmartAlarm(SmartAlarmModel smartAlarm, User userData) {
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
            String procedureName = "Smart_Alarm_Insert";
            MapSqlParameterSource parameterSourceProcedure = new MapSqlParameterSource()
                    .addValue("user_id", smartAlarm.getUserID())
                    .addValue("Alarm_Days", smartAlarm.getAlarmDays())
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
                eventPublisher.publishEvent(new OnUserAlarmCreationEvent(this, smartAlarm, userData));
                return affectedRows;
            }

        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Adding Smart Alarm", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int updateSmartAlarm(UUID smartAlarmID, SmartAlarmModel smartAlarm) {
        try {
            if (smartAlarmID == null || smartAlarm == null) {
                throw new SleepDataException("Invalid Smart Alarm ID or Smart Alarm Data");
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
            String updateSmartAlarmQuery = "UPDATE smart_alarm SET alarm_days = :alarm_days, alarm_time = :alarm_time WHERE smart_alarm_id = :smart_alarm_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("alarm_days", smartAlarm.getAlarmDays())
                    .addValue("alarm_time", smartAlarm.getAlarmTime())
                    .addValue("smart_alarm_id", smartAlarmID);
            return springDataOperations.executeCommand(updateSmartAlarmQuery, parameterSource);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Updating Smart Alarm", e);
        }
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public int deleteSmartAlarm(UUID smartAlarmID, UUID userID) {
        try {
            if (smartAlarmID == null || userID == null) {
                throw new SleepDataException("Invalid Smart Alarm ID or User ID");
            }
            String deleteAlarmStatement = "DELETE FROM smart_alarm WHERE smart_alarm_id = :smart_alarm_id AND user_id = :user_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("smart_alarm_id", smartAlarmID)
                    .addValue("user_id", userID);
            return springDataOperations.executeCommand(deleteAlarmStatement, parameterSource);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Deleting Smart Alarm", e);
        }

    }

    @Override
    public Optional<SmartAlarmModel> getSmartAlarm(UUID smartAlarmID, UUID userID) {
        try {
            String getAlarmDataQuery = "SELECT * FROM Table(get_smart_alarm(:smart_alarm_id, :user_id))";
            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("smart_alarm_id", smartAlarmID)
                    .addValue("user_id", userID);
            return springDataOperations.querySingle(getAlarmDataQuery, parameterSource, SmartAlarmModel.class);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Retrieving Smart Alarm", e);
        }
    }

    @Override
    public List<SmartAlarmModel> getAllSmartAlarms(UUID userID) {
        try {
            String getAlarmDataQuery = "SELECT * FROM Table(get_all_smart_alarms(:user_id))";
            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", userID);
            return springDataOperations.queryData(getAlarmDataQuery, parameterSource, SmartAlarmModel.class);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Retrieving All Smart Alarms For User: " + userID, e);
        }
    }

    @Override
    @Scheduled(cron = "0 * * * * *")
    public void smartAlarmNotificationMail() {
        try {
            String getAlarmDataQuery = "SELECT * FROM Table(smart_alarm_Job(:localDateTime))";
            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("localDateTime", java.time.LocalDateTime.now());
            List<SmartAlarmModel> alarmData = springDataOperations.queryData(getAlarmDataQuery, parameterSource, SmartAlarmModel.class);
            alarmData.forEach(this::smartAlarmNotificationMail);
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Sending Smart Alarm Notification", e);
        }
    }

    private void smartAlarmNotificationMail(SmartAlarmModel alarmData) {
        try {
            String getUserData = "Select * from users where user_id = :user_id";
            SqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", alarmData.getUserID());
            Optional<User> userData = springDataOperations.querySingle(getUserData, parameterSource, User.class);
            if (userData.isEmpty()) {
                throw new SleepDataException("No User Data Found For User ID: " + alarmData.getUserID());
            }
            String mailSubject = "Smart Alarm Notification";
            String mailBody = "Hi " + userData.get().getUserName() + ",\n\n" +
                    "Your Smart Alarm has been triggered at " + alarmData.getAlarmTime() + " on " + alarmData.getAlarmDays() + ".\n\n" +
                    "Regards,\n" +
                    "Fitness App Team";
            eventPublisher.publishEvent(new ScheduledAlarmCreationEvent(this, alarmData, userData.get()));
        } catch (Exception e) {
            throw new SleepDataException("An Error Occurred While Sending Smart Alarm Notification", e);
        }
    }
}
