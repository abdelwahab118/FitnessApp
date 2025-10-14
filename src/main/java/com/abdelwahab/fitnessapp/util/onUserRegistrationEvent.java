package com.abdelwahab.fitnessapp.util;

import com.abdelwahab.fitnessapp.models.userModels.User;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

@Component
public class onUserRegistrationEvent extends ApplicationEvent {
    private final User user;

    public onUserRegistrationEvent(Object source, User user) {
        super(source);
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
