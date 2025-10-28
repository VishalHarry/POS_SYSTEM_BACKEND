package com.authSystem.Exceptions;



public class StockAlreadyExistsException extends RuntimeException {
    public StockAlreadyExistsException(String productId) {
        super("Stock already exists for product ID: " + productId);
    }
}
