package com.renttrack.service;

import com.renttrack.dto.SettingsDTO;
import com.renttrack.entity.Settings;
import com.renttrack.entity.User;
import com.renttrack.repository.SettingsRepository;
import com.renttrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {

    @Autowired
    private SettingsRepository settingsRepository;

    @Autowired
    private UserRepository userRepository;

    public SettingsDTO getSettings(String userId) {
        return settingsRepository.findByUserId(userId)
                .map(this::convertToDTO)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found"));
                    Settings defaultSettings = Settings.builder()
                            .user(user)
                            .notificationEmail(true)
                            .notificationSms(false)
                            .paymentReminderDays(1)
                            .theme("light")
                            .language("en")
                            .build();
                    settingsRepository.save(defaultSettings);
                    return convertToDTO(defaultSettings);
                });
    }

    public SettingsDTO updateSettings(String userId, SettingsDTO dto) {
        Settings settings = settingsRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found"));
                    return Settings.builder().user(user).build();
                });

        settings.setNotificationEmail(dto.getNotificationEmail());
        settings.setNotificationSms(dto.getNotificationSms());
        settings.setPaymentReminderDays(dto.getPaymentReminderDays());
        settings.setTheme(dto.getTheme());
        settings.setLanguage(dto.getLanguage());

        Settings saved = settingsRepository.save(settings);
        return convertToDTO(saved);
    }

    private SettingsDTO convertToDTO(Settings settings) {
        return SettingsDTO.builder()
                .id(settings.getId())
                .notificationEmail(settings.getNotificationEmail())
                .notificationSms(settings.getNotificationSms())
                .paymentReminderDays(settings.getPaymentReminderDays())
                .theme(settings.getTheme())
                .language(settings.getLanguage())
                .build();
    }
}