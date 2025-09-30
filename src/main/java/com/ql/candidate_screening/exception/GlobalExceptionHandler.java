package com.ql.candidate_screening.exception;

import com.ql.candidate_screening.payloads.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({Exception.class, RuntimeException.class})
    public ResponseEntity<ApiResponse<String>> handleAllExceptions(Exception ex) {
        String message = "An unexpected error occurred: " + ex.getMessage();
        return new ResponseEntity<>(new ApiResponse<>(500, false, "", ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
