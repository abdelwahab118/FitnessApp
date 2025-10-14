package com.abdelwahab.fitnessapp.exceptions;

public class StepsActivityException extends RuntimeException {
    private Exception cause;

    public StepsActivityException(String message) {
        super(message);
    }

    public StepsActivityException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }
}
