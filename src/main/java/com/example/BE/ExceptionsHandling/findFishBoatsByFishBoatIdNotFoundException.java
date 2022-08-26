package com.example.BE.ExceptionsHandling;

public class findFishBoatsByFishBoatIdNotFoundException extends RuntimeException {
    public findFishBoatsByFishBoatIdNotFoundException(String message) {
        super(message);
    }
}
