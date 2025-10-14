package com.abdelwahab.fitnessapp.controller;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.sleepModels.*;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SleepDataCrudInterface;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SmartAlarmInterface;
import com.abdelwahab.fitnessapp.util.RequestAndResponseMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController()
@RequestMapping("/MyFitness/Sleep")
public class SleepTrackingController {
    private final SleepDataCrudInterface sleepDataCrudInterface;
    private final SmartAlarmInterface smartAlarmInterface;
    private final String userHeaderName = "userData";

    @Autowired
    public SleepTrackingController(SleepDataCrudInterface sleepDataCrudInterface, SmartAlarmInterface smartAlarmInterface) {
        this.sleepDataCrudInterface = sleepDataCrudInterface;
        this.smartAlarmInterface = smartAlarmInterface;
    }

    @GetMapping("/data")
    public ResponseEntity<GlobalResponseModel> getSleepData(HttpServletRequest request, @RequestParam UUID sleepID) {
        try {
            if (sleepID == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GlobalResponseModel(400, "Sleep ID Is Required", null));
            }
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            SleepDataModel sleepDataModel = sleepDataCrudInterface.getSleepData(sleepID, userData.getUserID());
            if (sleepDataModel == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GlobalResponseModel(404, "Sleep Data Not Found", null));
            }
            SleepDataResponseModel mappedSleepData = RequestAndResponseMapper.mapToSleepDataResponseModel(sleepDataModel);
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "Sleep Data Retrieved Successfully", mappedSleepData));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Retrieve Sleep Data", null));
        }
    }

    @PostMapping("/data")
    public ResponseEntity<GlobalResponseModel> postUserSleepData(@RequestBody @Validated SleepDataModel sleepDataModel, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = sleepDataCrudInterface.addSleepData(sleepDataModel);
            if (affectedRows == 1) {
                return ResponseEntity.status(HttpStatus.CREATED).body(new GlobalResponseModel(201, "Sleep Data Created Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create Sleep Data", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create Sleep Data", null));
        }
    }


    @PutMapping("/data")
    public ResponseEntity<GlobalResponseModel> updateUserSleepData(@RequestBody @Validated SleepDataModel sleepDataModel, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = sleepDataCrudInterface.updateSleepData(sleepDataModel);
            if (affectedRows == 1) {
                return ResponseEntity.status(200).body(new GlobalResponseModel(200, "Sleep Data Updated Successfully", null));
            } else {
                return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Update Sleep Data", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Update Sleep Data", null));
        }
    }

    @DeleteMapping("/data")
    public ResponseEntity<GlobalResponseModel> deleteUserSleepData(@RequestParam UUID sleepID, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = sleepDataCrudInterface.deleteSleepData(sleepID, userData.getUserID());
            if (affectedRows == 1) {
                return ResponseEntity.status(200).body(new GlobalResponseModel(200, "Sleep Data Deleted Successfully", null));
            } else {
                return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Delete Sleep Data", null));
            }
        } catch (Exception ex) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Delete Sleep Data", null));
        }
    }


    @PostMapping("/smartAlarm")
    public ResponseEntity<GlobalResponseModel> createUserSmartAlarm(@RequestBody @Validated SmartAlarmRequestModel smartAlarmModel, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            SmartAlarmModel mappedSmartAlarmData = RequestAndResponseMapper.mapSmartAlarmRequest(smartAlarmModel, userData.getUserID());
            int affectedRows = smartAlarmInterface.addSmartAlarm(mappedSmartAlarmData, userData);
            if (affectedRows == 1) {
                return ResponseEntity.status(HttpStatus.CREATED).body(new GlobalResponseModel(201, "Smart Alarm Created Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create Smart Alarm", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Create Smart Alarm", null));
        }
    }

    @PutMapping("/smartAlarm/{smartAlarmID}")
    public ResponseEntity<GlobalResponseModel> updateUserSmartAlarm(@RequestBody @Validated SmartAlarmRequestModel smartAlarmModel, @PathVariable UUID smartAlarmID, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            SmartAlarmModel mappedSmartAlarmData = RequestAndResponseMapper.mapSmartAlarmRequest(smartAlarmModel, userData.getUserID());
            int affectedRows = smartAlarmInterface.updateSmartAlarm(smartAlarmID, mappedSmartAlarmData);
            if (affectedRows == 1) {
                return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "Smart Alarm Updated Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update Smart Alarm", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Update Smart Alarm", null));
        }
    }

    @DeleteMapping("/smartAlarm")
    public ResponseEntity<GlobalResponseModel> deleteUserSmartAlarm(@RequestParam UUID smartAlarmID, HttpServletRequest request) {
        try {
            if (smartAlarmID == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GlobalResponseModel(400, "Alarm ID Is Required", null));
            }
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            int affectedRows = smartAlarmInterface.deleteSmartAlarm(smartAlarmID, userData.getUserID());
            if (affectedRows == 1) {
                return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "Smart Alarm Deleted Successfully", null));
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete Smart Alarm", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Delete Smart Alarm", null));
        }
    }

    @GetMapping("/smartAlarm/{alarmID}")
    public ResponseEntity<GlobalResponseModel> getUserSmartAlarm(HttpServletRequest request, @PathVariable UUID alarmID) {
        try {
            if (alarmID == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GlobalResponseModel(400, "Alarm ID Is Required", null));
            }
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            Optional<SmartAlarmModel> smartAlarmData = smartAlarmInterface.getSmartAlarm(alarmID, userData.getUserID());
            if (smartAlarmData.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new GlobalResponseModel(404, "Smart Alarm Not Found", null));
            }
            SmartAlarmResponseModel smartAlarmResponseModel = RequestAndResponseMapper.mapSmartAlarmResponse(smartAlarmData.get());
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "Smart Alarm Retrieved Successfully", smartAlarmResponseModel));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Retrieve Smart Alarm Data", null));
        }
    }

    @GetMapping("/smartAlarm")
    public ResponseEntity<GlobalResponseModel> getAllUserAlarms(HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute(userHeaderName);
            if (userData == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new GlobalResponseModel(401, "Invalid User Data", null));
            }
            return ResponseEntity.status(HttpStatus.OK).body(new GlobalResponseModel(200, "Smart Alarm Retrieved Successfully", smartAlarmInterface.getAllSmartAlarms(userData.getUserID())));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, "Failed To Retrieve Smart Alarm Data", null));
        }
    }
}
