package com.devconnect.DevConnect.exception;

public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException() {
        super("Invalid Email or Password");
    }
}