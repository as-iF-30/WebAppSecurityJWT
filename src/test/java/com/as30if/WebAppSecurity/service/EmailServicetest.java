package com.as30if.WebAppSecurity.service;

import com.as30if.WebAppSecurity.Service.EmailService;
import com.as30if.WebAppSecurity.sheduler.UserSheduler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServicetest {
    @Autowired
    EmailService emailService;

    @Autowired
    UserSheduler userSheduler;

    @Test
    public void sendEmail(){
        String to = "asif96008@gmail.com";
        String subject = "testing";
        String body = "Test Test";

        emailService.sendMail(to, subject, body);
    }

    @Test
    public void sendSentimentemail(){
        userSheduler.fetchUsersAndSendSaMail();
    }
}
