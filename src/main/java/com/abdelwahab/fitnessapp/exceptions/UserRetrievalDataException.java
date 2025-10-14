package com.abdelwahab.fitnessapp.exceptions;

public class UserRetrievalDataException extends RuntimeException {
    private Exception cause;

    public UserRetrievalDataException(String message) {
        super(message);
    }

    public UserRetrievalDataException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }
}
