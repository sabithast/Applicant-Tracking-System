package org.example.ats.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }


    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }


    public void sendApplicationMail(String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Application Received - ATS");
        message.setText(
                "Hello " + name + ",\n\n" +
                        "Your application has been successfully submitted.\n" +
                        "Our HR team will contact you soon.\n\n" +
                        "Regards,\nATS Team"
        );
        mailSender.send(message);
    }
}
