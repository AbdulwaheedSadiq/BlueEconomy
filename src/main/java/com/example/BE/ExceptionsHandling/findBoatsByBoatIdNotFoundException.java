package com.example.BE.ExceptionsHandling;

public class findBoatsByBoatIdNotFoundException extends RuntimeException {
    public findBoatsByBoatIdNotFoundException(String message) {
        super(message);
    }
}
