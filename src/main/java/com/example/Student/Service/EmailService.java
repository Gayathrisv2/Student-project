package com.example.Student.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendRegistrationMail(String toEmail, String name) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Registration Successful 🎉");
        message.setText(
            "Hello " + name + ",\n\n" +
            "Your registration was successful.\n\n" +
            "You can now login using your credentials.\n\n" +
            "Regards,\nStudent Management Team"
        );

        mailSender.send(message);
    }
}
