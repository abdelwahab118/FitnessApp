package com.abdelwahab.fitnessapp.exceptions;

import com.abdelwahab.fitnessapp.models.GlobalResponseModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandling {
    @ExceptionHandler({RuntimeException.class})
    public ResponseEntity<GlobalResponseModel> handleException(RuntimeException exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GlobalResponseModel(500, exception.getMessage(), null));
    }
}
