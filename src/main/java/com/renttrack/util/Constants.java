package com.renttrack.util;

public class Constants {

    // Payment Status
    public static final String PAYMENT_STATUS_DUE = "due";
    public static final String PAYMENT_STATUS_PAID = "paid";
    public static final String PAYMENT_STATUS_OVERDUE = "overdue";
    public static final String PAYMENT_STATUS_CANCELLED = "cancelled";

    // Tenant Status
    public static final String TENANT_STATUS_ACTIVE = "active";
    public static final String TENANT_STATUS_INACTIVE = "inactive";
    public static final String TENANT_STATUS_EVICTED = "evicted";

    // User Roles
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_LANDLORD = "LANDLORD";
    public static final String ROLE_TENANT = "TENANT";

    // Upload Status
    public static final String UPLOAD_STATUS_PROCESSING = "processing";
    public static final String UPLOAD_STATUS_COMPLETED = "completed";
    public static final String UPLOAD_STATUS_FAILED = "failed";

    // Activity Types
    public static final String ACTIVITY_LOGIN = "login";
    public static final String ACTIVITY_LOGOUT = "logout";
    public static final String ACTIVITY_TENANT_CREATED = "tenant_created";
    public static final String ACTIVITY_TENANT_UPDATED = "tenant_updated";
    public static final String ACTIVITY_TENANT_DELETED = "tenant_deleted";
    public static final String ACTIVITY_PAYMENT_RECEIVED = "payment_received";
    public static final String ACTIVITY_FILE_UPLOADED = "file_uploaded";

    // Default Values
    public static final int DEFAULT_PAGE_SIZE = 20;
    public static final int DEFAULT_PAGE_NUMBER = 1;
    public static final long MAX_FILE_SIZE = 50 * 1024 * 1024; // 50MB
    public static final int REMINDER_DAYS_BEFORE = 1;

    // Date Formats
    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String MONTH_FORMAT = "yyyy-MM";

    // API Response Messages
    public static final String SUCCESS_MESSAGE = "Operation completed successfully";
    public static final String ERROR_MESSAGE = "An error occurred";
    public static final String NOT_FOUND_MESSAGE = "Resource not found";
    public static final String UNAUTHORIZED_MESSAGE = "Unauthorized access";
    public static final String FORBIDDEN_MESSAGE = "Access forbidden";

    // Validation Messages
    public static final String INVALID_EMAIL = "Invalid email format";
    public static final String INVALID_PHONE = "Invalid phone number";
    public static final String INVALID_PASSWORD = "Password must be at least 6 characters";
    public static final String REQUIRED_FIELD = "This field is required";

    // Email Templates
    public static final String EMAIL_SUBJECT_PAYMENT_REMINDER = "Rent Payment Reminder";
    public static final String EMAIL_SUBJECT_PAYMENT_CONFIRMATION = "Payment Received";
    public static final String EMAIL_SUBJECT_PASSWORD_RESET = "Password Reset Request";
}