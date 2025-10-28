package com.authSystem.Exceptions;



public class SaleNotFoundException extends RuntimeException {
    public SaleNotFoundException(String saleId) {
        super("Sale not found with ID: " + saleId);
    }
}
