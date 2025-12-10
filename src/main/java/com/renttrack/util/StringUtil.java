package com.renttrack.util;

public class StringUtil {

    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    public static boolean equals(String str1, String str2) {
        return str1 != null && str1.equals(str2);
    }

    public static boolean equalsIgnoreCase(String str1, String str2) {
        return str1 != null && str1.equalsIgnoreCase(str2);
    }

    public static String trim(String str) {
        return str == null ? "" : str.trim();
    }

    public static String toUpperCase(String str) {
        return str == null ? null : str.toUpperCase();
    }

    public static String toLowerCase(String str) {
        return str == null ? null : str.toLowerCase();
    }

    public static String capitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    public static String substring(String str, int start, int end) {
        if (isEmpty(str)) {
            return str;
        }
        return str.substring(start, end);
    }

    public static String replace(String str, String oldStr, String newStr) {
        if (isEmpty(str)) {
            return str;
        }
        return str.replace(oldStr, newStr);
    }

    public static String replaceAll(String str, String regex, String replacement) {
        if (isEmpty(str)) {
            return str;
        }
        return str.replaceAll(regex, replacement);
    }

    public static boolean startsWith(String str, String prefix) {
        return str != null && str.startsWith(prefix);
    }

    public static boolean endsWith(String str, String suffix) {
        return str != null && str.endsWith(suffix);
    }

    public static boolean contains(String str, String substring) {
        return str != null && str.contains(substring);
    }

    public static int indexOf(String str, String substring) {
        return str == null ? -1 : str.indexOf(substring);
    }

    public static int length(String str) {
        return str == null ? 0 : str.length();
    }

    public static String join(String delimiter, String... strings) {
        return String.join(delimiter, strings);
    }

    public static String[] split(String str, String delimiter) {
        return str == null ? new String[0] : str.split(delimiter);
    }

    public static String repeat(String str, int count) {
        if (isEmpty(str) || count <= 0) {
            return "";
        }
        return str.repeat(count);
    }

    public static String padStart(String str, int length, char padChar) {
        if (length <= str.length()) {
            return str;
        }
        return repeat(String.valueOf(padChar), length - str.length()) + str;
    }

    public static String padEnd(String str, int length, char padChar) {
        if (length <= str.length()) {
            return str;
        }
        return str + repeat(String.valueOf(padChar), length - str.length());
    }

    public static String truncate(String str, int length) {
        if (isEmpty(str) || str.length() <= length) {
            return str;
        }
        return str.substring(0, length) + "...";
    }

    public static boolean matches(String str, String regex) {
        return str != null && str.matches(regex);
    }
}