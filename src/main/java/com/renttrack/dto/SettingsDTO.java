package com.renttrack.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SettingsDTO {
    private String id;
    private Boolean notificationEmail;
    private Boolean notificationSms;
    private Integer paymentReminderDays;
    private String theme;
    private String language;
}