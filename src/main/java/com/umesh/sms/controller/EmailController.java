package com.umesh.sms.controller;

import com.umesh.sms.dto.EmailRequestDto;
import com.umesh.sms.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/send")
    public String sendEmail(@RequestBody EmailRequestDto request) {

        emailService.sendEmail(
                request.getTo(),
                request.getSubject(),
                request.getBody()
        );

        return "Email Sent Successfully!";
    }
}
