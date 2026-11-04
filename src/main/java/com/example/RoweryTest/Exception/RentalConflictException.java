package com.example.rowerytest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class RentalConflictException extends RuntimeException {

    public RentalConflictException(String message) {
        super(message);
    }
}