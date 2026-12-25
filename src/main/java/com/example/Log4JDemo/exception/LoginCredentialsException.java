package com.example.Log4JDemo.exception;

public class LoginCredentialsException extends RuntimeException {
    public LoginCredentialsException(String message) {
        super(message);
    }
}
