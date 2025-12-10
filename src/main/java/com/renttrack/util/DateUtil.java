package com.renttrack.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtil {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");

    public static String formatDate(LocalDate date) {
        return date.format(DATE_FORMATTER);
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        return dateTime.format(DATETIME_FORMATTER);
    }

    public static String formatMonth(YearMonth month) {
        return month.format(MONTH_FORMATTER);
    }

    public static LocalDate parseDate(String dateString) {
        return LocalDate.parse(dateString, DATE_FORMATTER);
    }

    public static LocalDateTime parseDateTime(String dateTimeString) {
        return LocalDateTime.parse(dateTimeString, DATETIME_FORMATTER);
    }

    public static YearMonth parseMonth(String monthString) {
        return YearMonth.parse(monthString, MONTH_FORMATTER);
    }

    public static String getTodayAsString() {
        return formatDate(LocalDate.now());
    }

    public static String getCurrentMonthAsString() {
        return formatMonth(YearMonth.now());
    }

    public static LocalDate addDays(LocalDate date, int days) {
        return date.plusDays(days);
    }

    public static LocalDate subtractDays(LocalDate date, int days) {
        return date.minusDays(days);
    }

    public static long getDaysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    public static boolean isToday(String dateString) {
        try {
            LocalDate date = parseDate(dateString);
            return date.equals(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isOverdue(String dateString) {
        try {
            LocalDate date = parseDate(dateString);
            return date.isBefore(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isUpcoming(String dateString, int days) {
        try {
            LocalDate date = parseDate(dateString);
            LocalDate today = LocalDate.now();
            LocalDate upcoming = today.plusDays(days);
            return date.isBefore(upcoming) || date.equals(upcoming);
        } catch (Exception e) {
            return false;
        }
    }

    public static String getMonthName(int month) {
        return switch (month) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Unknown";
        };
    }
}