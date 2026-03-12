package com.workflow.demo.exception;

public class InvalidPasswordReset extends RuntimeException {
    public InvalidPasswordReset(String message) {
        super(message);
    }
}
