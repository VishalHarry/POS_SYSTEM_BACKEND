package com.authSystem.Exceptions;


public class SaleItemNotFoundException extends RuntimeException {
    public SaleItemNotFoundException(String saleItemId) {
        super("Sale item not found with ID: " + saleItemId);
    }
}
