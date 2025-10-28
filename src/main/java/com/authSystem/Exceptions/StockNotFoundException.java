package com.authSystem.Exceptions;



public class StockNotFoundException extends RuntimeException {
    public StockNotFoundException(String stockId) {
        super("Stock not found with ID: " + stockId);
    }
}

