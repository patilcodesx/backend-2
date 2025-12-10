package com.renttrack.util;

import java.util.HashMap;
import java.util.Map;

public class ResponseUtil {

    public static Map<String, Object> successResponse(String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", message);
        response.put("data", data);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    public static Map<String, Object> successResponse(String message) {
        return successResponse(message, null);
    }

    public static Map<String, Object> errorResponse(String message, Object error) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("error", error);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    public static Map<String, Object> errorResponse(String message) {
        return errorResponse(message, null);
    }

    public static Map<String, Object> notFoundResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("status", 404);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    public static Map<String, Object> unauthorizedResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("status", 401);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    public static Map<String, Object> forbiddenResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("status", 403);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }

    public static Map<String, Object> validationErrorResponse(String message, Map<String, String> errors) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("errors", errors);
        response.put("status", 400);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
}