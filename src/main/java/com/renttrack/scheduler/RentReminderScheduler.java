package com.renttrack.scheduler;

import com.renttrack.entity.Payment;
import com.renttrack.entity.Tenant;
import com.renttrack.repository.PaymentRepository;
import com.renttrack.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RentReminderScheduler {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private EmailService emailService;

    // Run every day at 9 AM
    @Scheduled(cron = "0 0 9 * * *")
    public void sendRentReminders() {
        List<Payment> duePayments = paymentRepository.findByStatus("due");

        for (Payment payment : duePayments) {
            Tenant tenant = payment.getTenant();

            // Check if due date is today or tomorrow
            if (isReminderDay(payment.getDueDate())) {
                emailService.sendRentReminder(
                        tenant.getEmail(),
                        tenant.getName(),
                        payment.getAmount(),
                        payment.getDueDate()
                );
                System.out.println("Reminder sent to: " + tenant.getEmail());
            }
        }
    }

    // Run at 11:59 PM daily to mark overdue payments
    @Scheduled(cron = "0 59 23 * * *")
    public void markOverduePayments() {
        List<Payment> duePayments = paymentRepository.findByStatus("due");

        for (Payment payment : duePayments) {
            LocalDate due = LocalDate.parse(payment.getDueDate());
            LocalDate today = LocalDate.now();

            if (due.isBefore(today)) {
                payment.setStatus("overdue");
                paymentRepository.save(payment);
                System.out.println("Payment marked overdue: " + payment.getId());
            }
        }
    }

    private boolean isReminderDay(String dueDate) {
        try {
            LocalDate due = LocalDate.parse(dueDate);
            LocalDate today = LocalDate.now();
            return due.equals(today) || due.equals(today.plusDays(1));
        } catch (Exception e) {
            return false;
        }
    }
}