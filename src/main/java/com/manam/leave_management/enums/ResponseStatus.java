package com.manam.leave_management.enums;


public enum ResponseStatus {

    // Success
    SUCCESS("200", "Request successful"),
    FAILURE("500", "Request Failed"),
    CREATED("201", "Resource created"),
    NO_CONTENT("204", "No content"),

    // Client errors
    BAD_REQUEST("400", "Invalid request"),
    UNAUTHORIZED("401", "Authentication required"),
    FORBIDDEN("403", "Access denied"),
    NOT_FOUND("404", "Resource not found"),
    VALIDATION_ERROR("422", "Validation failed"),

    // Server errors
    SERVER_ERROR("500", "Internal server error"),
	ALREADY_REPORTED("500","Already Reported");
	


    private final String code;
    private final String message;

    ResponseStatus(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String code() {
        return code;
    }

    public String message() {
        return message;
    }
}
