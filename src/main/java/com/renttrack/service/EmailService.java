package com.renttrack.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendRentReminder(String tenantEmail, String tenantName, Double amount, String dueDate) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(tenantEmail);
        message.setSubject("Rent Payment Reminder");
        message.setText(String.format(
                "Dear %s,\n\n" +
                        "This is a reminder that your rent payment of ₹%.2f is due on %s.\n\n" +
                        "Please make the payment on time.\n\n" +
                        "Best regards,\nRentTrack Team",
                tenantName, amount, dueDate
        ));

        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }

    public void sendPaymentConfirmation(String tenantEmail, String tenantName, Double amount, String paidDate) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(tenantEmail);
        message.setSubject("Payment Received");
        message.setText(String.format(
                "Dear %s,\n\n" +
                        "We have received your rent payment of ₹%.2f on %s.\n\n" +
                        "Thank you for your timely payment.\n\n" +
                        "Best regards,\nRentTrack Team",
                tenantName, amount, paidDate
        ));

        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }

    public void sendPasswordReset(String email, String resetToken) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Password Reset Request");
        message.setText(String.format(
                "Click the link below to reset your password:\n\n" +
                        "http://localhost:5173/reset-password?token=%s\n\n" +
                        "This link expires in 24 hours.\n\n" +
                        "If you didn't request this, please ignore this email.",
                resetToken
        ));

        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}