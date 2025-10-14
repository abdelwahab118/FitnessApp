package com.abdelwahab.fitnessapp.services.servicesInterface.genericInterfaces;

import java.util.List;

public interface SendMail
{
    void sendMail(List<String> to, String subject, String body, boolean isHtmlBodyType);
}