package com.umesh.sms;

import com.umesh.sms.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailSenderTest {

    @Autowired
    private EmailService emailService;
    @Test
    public void sendEmailTest(){
        System.out.println("Sending email");
        emailService.sendEmail("yumeshkumar6566@gmail.com","Your HackerRank SF Java+Spring+Angular Developer Hiring Test Invitation","Go through test cases before starting the code as they are must to be passed\n" +
                "Form field name should be same as of test cases otherwise they will fail.\n" +
                "Even form input properties (e.g. background color etc has to match exactly as named in test cases) and also the events. For e.g. if to accomplish something you are using keyUp and in test cases they have used some other event like onBlur then you must use onBlur.");

    }
}
