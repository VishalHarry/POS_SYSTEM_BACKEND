package com.authSystem.Exceptions;


public class PriceHistoryNotFoundException extends RuntimeException {
    public PriceHistoryNotFoundException(String id) {
        super("Price history not found for product id: " + id);
    }
}

