package com.renttrack.util;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                    "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    private static final String PHONE_PATTERN = "^[0-9]{10}$";

    private static final String GOVT_ID_PATTERN = "^[A-Za-z0-9]{8,12}$";

    private static final Pattern EMAIL_REGEX = Pattern.compile(EMAIL_PATTERN);
    private static final Pattern PHONE_REGEX = Pattern.compile(PHONE_PATTERN);
    private static final Pattern GOVT_ID_REGEX = Pattern.compile(GOVT_ID_PATTERN);

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return EMAIL_REGEX.matcher(email).matches();
    }

    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        return PHONE_REGEX.matcher(phone).matches();
    }

    public static boolean isValidGovtId(String govtId) {
        if (govtId == null || govtId.isEmpty()) {
            return false;
        }
        return GOVT_ID_REGEX.matcher(govtId).matches();
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.length() < 6) {
            return false;
        }
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasLowercase = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        return hasDigit;
    }

    public static boolean isValidName(String name) {
        return name != null && !name.isEmpty() && name.length() >= 2 && name.length() <= 100;
    }

    public static boolean isValidAmount(Double amount) {
        return amount != null && amount > 0;
    }

    public static boolean isValidURL(String url) {
        try {
            new java.net.URL(url);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }
}