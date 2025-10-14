package com.abdelwahab.fitnessapp.exceptions;

public class SleepDataException extends RuntimeException {
    private Exception cause;

    public SleepDataException(String message) {
        super(message);
    }

    public SleepDataException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }
}
