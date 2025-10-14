package com.abdelwahab.fitnessapp.controller.Pending;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import com.abdelwahab.fitnessapp.models.sleepModels.SleepDataModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SleepDataCrudInterface;
import com.abdelwahab.fitnessapp.services.servicesInterface.sleepInterfaces.SmartAlarmInterface;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEvent;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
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
            User userData = (User) request.getAttribute("userData");
            Objects.requireNonNull(userData, "User Data Is Null");
            SleepDataModel sleepDataModel = sleepDataCrudInterface.getSleepData(sleepID, userData.getUserID());
            return ResponseEntity.status(200).body(new GlobalResponseModel(200, "Sleep Data Retrieved Successfully", sleepDataModel));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Retrieve Sleep Data", null));
        }
    }

    @PostMapping("/data")
    public ResponseEntity<GlobalResponseModel> postUserSleepData(@RequestBody SleepDataModel sleepDataModel, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute("userData");
            Objects.requireNonNull(userData, "User Data Is Null");
            int affectedRows = sleepDataCrudInterface.addSleepData(sleepDataModel);
            if (affectedRows == 1) {
                return ResponseEntity.status(200).body(new GlobalResponseModel(200, "Sleep Data Updated Successfully", sleepDataModel));
            } else {
                return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Update Sleep Data", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new GlobalResponseModel(500, "Failed To Create Sleep Data", null));
        }
    }


    @PutMapping("/data")
    public ResponseEntity<GlobalResponseModel> updateUserSleepData(@RequestBody SleepDataModel sleepDataModel, HttpServletRequest request) {
        try {
            User userData = (User) request.getAttribute("userData");
            Objects.requireNonNull(userData, "User Data Is Null");
            int affectedRows = sleepDataCrudInterface.updateSleepData(sleepDataModel);
            if (affectedRows == 1) {
                return ResponseEntity.status(200).body(new GlobalResponseModel(200, "Sleep Data Updated Successfully", sleepDataModel));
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
            User userData = (User) request.getAttribute("userData");
            Objects.requireNonNull(userData, "User Data Is Null");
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

}
