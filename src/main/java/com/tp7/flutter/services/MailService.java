package com.tp7.flutter.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;


@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(toEmail);
            helper.setSubject("Votre code OTP pour réinitialiser le mot de passe");
            helper.setText(
                "<h3>Bonjour,</h3>" +
                "<p>Votre code OTP pour réinitialiser votre mot de passe est :</p>" +
                "<h2 style='color:blue;'>" + otp + "</h2>" +
                "<p>Ce code est valable 10 minutes.</p>",
                true
            );

            mailSender.send(message);
            System.out.println("Email OTP envoyé à " + toEmail);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
