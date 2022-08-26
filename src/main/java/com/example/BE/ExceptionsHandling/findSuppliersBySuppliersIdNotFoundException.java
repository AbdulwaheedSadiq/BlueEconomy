package com.example.BE.ExceptionsHandling;

public class findSuppliersBySuppliersIdNotFoundException extends RuntimeException {
    public findSuppliersBySuppliersIdNotFoundException(String message) {
        super(message);
    }
}
