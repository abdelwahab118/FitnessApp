package com.abdelwahab.fitnessapp.exceptions;

public class SendMailException extends RuntimeException {
    private Exception cause;
    public SendMailException(String message) {
        super(message);
    }
    public SendMailException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }
    public Exception getCause() {
        return cause;
    }
}
