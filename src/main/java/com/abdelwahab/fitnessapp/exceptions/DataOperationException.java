package com.abdelwahab.fitnessapp.exceptions;

public class DataOperationException extends RuntimeException {
    private final Exception cause;
    public DataOperationException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }
}
