package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.genericInterfaces.SendMail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OnUserAlarmListener {
    private final SendMail mailService;

    @Autowired
    public OnUserAlarmListener(SendMail mailService) {
        this.mailService = mailService;
    }

    @EventListener
    public void handleAlarm(OnUserAlarmCreationEvent event) {
        SmartAlarmModel alarmData = event.getSmartAlarmModel();
        User userData = event.getUserData();
        String mailBody = "An alarm has been created for you, please check your app to manage it." +
                "and Email will be sent to you when the alarm is triggered. at" + alarmData.getAlarmTime()
                + " at the Following Days: " + String.join(",", alarmData.getAlarmDays());
        mailService.sendMail(List.of(userData.getEmail()), "Alarm Creation", mailBody, false);
    }

}
