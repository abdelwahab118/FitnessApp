package com.abdelwahab.fitnessapp.exceptions;

public class NutritionPlanException extends RuntimeException {
    private Exception cause;
    public NutritionPlanException(String message) {
        super(message);
    }
    public NutritionPlanException(String message, Exception cause) {
        super(message);
        this.cause = cause;
    }
    public Exception getCause() {
        return cause;
    }
}
