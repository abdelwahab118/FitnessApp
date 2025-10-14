package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.genericInterfaces.SendMail;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;

import java.util.List;

public class UserRegistrationListener {
    private final SendMail mailService;

    public UserRegistrationListener(SendMail mailService) {

        this.mailService = mailService;
    }

    @Async
    @EventListener
    public void handleRegistration(onUserRegistrationEvent event) {
        User userData = event.getUser();
        String mailBody = "Thank you for registering, " + userData.getUserName() + "!";
        mailService.sendMail(List.of(userData.getEmail()), "Welcome To My Fitness App", mailBody, false);
    }
}
