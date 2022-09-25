package com.example.BE.ExceptionsHandling;

public class findFishermansGroupMembersByfishermansGroupIdNotFoundException extends RuntimeException {
    public findFishermansGroupMembersByfishermansGroupIdNotFoundException(String s) {
        super(s);
    }
}
