package com.abdelwahab.fitnessapp.exceptions;

public class UserDataManagementException extends RuntimeException {
    private Exception cause;

    public UserDataManagementException(String message) {
        super(message);
    }

    public UserDataManagementException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }

    public Exception getCause() {
        return cause;
    }
}
