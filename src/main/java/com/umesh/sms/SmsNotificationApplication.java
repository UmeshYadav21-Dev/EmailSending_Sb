package com.umesh.sms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SmsNotificationApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmsNotificationApplication.class, args);
    }

}
