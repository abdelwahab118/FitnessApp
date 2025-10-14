package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.sleepModels.SmartAlarmModel;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.genericInterfaces.SendMail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ScheduledAlarmListener {
    private final SendMail mailService;

    @Autowired
    public ScheduledAlarmListener(SendMail mailService) {
        this.mailService = mailService;
    }

    @EventListener
    public void handleScheduledAlarm(ScheduledAlarmCreationEvent event) {
        SmartAlarmModel alarmData = event.getAlarmModel();
        User userData = event.getUserData();
        String mailBody = "Wake Up !!!!!!!!!!!!!";
        mailService.sendMail(List.of(userData.getEmail()), "Alarm", mailBody, false);

    }
}
