package com.umesh.sms.service.impl;

import com.umesh.sms.service.SmsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class SmsServiceImpl implements SmsService {

    @Value("${twilio.phone-number}")
    private String fromNumber;

    @Override
    @Async
    public String sendSms(String to, String message) {

        System.out.println("Sending SMS in thread: " + Thread.currentThread().getName());

        Message sms = Message.creator(
                new PhoneNumber(to),
                new PhoneNumber(fromNumber),
                message
        ).create();

        return sms.getSid();
    }
}
