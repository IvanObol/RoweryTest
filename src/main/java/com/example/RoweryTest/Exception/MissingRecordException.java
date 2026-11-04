package com.example.rowerytest.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class MissingRecordException extends RuntimeException {

    public MissingRecordException(String message) {
        super(message); }
}
