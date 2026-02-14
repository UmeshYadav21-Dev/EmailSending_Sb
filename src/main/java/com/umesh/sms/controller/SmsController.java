package com.umesh.sms.controller;

import com.umesh.sms.dto.SmsRequestDto;
import com.umesh.sms.service.SmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sms")
public class SmsController {

    @Autowired
    private final SmsService smsService;

    public SmsController(SmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping("/send")
    public String sendSms(@RequestBody SmsRequestDto request) {
        return smsService.sendSms(request.getTo(), request.getMessage());
    }
}
