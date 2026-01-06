package org.example.ats.controller;

import org.example.ats.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/mail")
public class MailController {

    private final EmailService emailService;

    public MailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/test")
    public String testMail() {
        emailService.sendEmail(
                "sabithas3553@gmail.com",
                "ATS Test Mail",
                "This is a test email from ATS project"
        );
        return "Mail Sent Successfully";
    }

}

