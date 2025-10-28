package com.authSystem.Exceptions;


public class AlertLogNotFoundException extends RuntimeException {
    public AlertLogNotFoundException(String alertLogId) {
        super("Alert log not found with ID: " + alertLogId);
    }
}

