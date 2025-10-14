package com.abdelwahab.fitnessapp.services.serviceImp.genericImp;

import com.abdelwahab.fitnessapp.exceptions.SendMailException;
import com.abdelwahab.fitnessapp.services.servicesInterface.genericInterfaces.SendMail;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SendMailImp implements SendMail {
    private final JavaMailSender javaMailSender;

    @Autowired
    public SendMailImp(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    @Override
    public void sendMail(List<String> to, String subject, String body, boolean isHtmlBodyType) {
        try {
            MimeMessage messageHelper = javaMailSender.createMimeMessage();
            MimeMessageHelper message = new MimeMessageHelper(messageHelper, "utf-8");
            for (String toPerson : to) {
                message.addTo(toPerson);
            }
            message.setSubject(subject);
            message.setText(body, isHtmlBodyType);
            javaMailSender.send(messageHelper);
        } catch (Exception e) {
            throw new SendMailException("Failed To Send Mail due to: " + e.getMessage(), e);
        }
    }
}
