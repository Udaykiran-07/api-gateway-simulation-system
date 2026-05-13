package com.uday.apigatewaysystem.exception;

public class ApiException
        extends RuntimeException {

    public ApiException(String message) {
        super(message);
    }
}