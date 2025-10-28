package com.authSystem.Exceptions;


public class StockLogNotFoundException extends RuntimeException {
    public StockLogNotFoundException(String id) {
        super("Stock log not found with ID: " + id);
    }
}
