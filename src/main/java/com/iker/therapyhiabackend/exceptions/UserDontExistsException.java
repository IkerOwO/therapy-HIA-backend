package com.iker.therapyhiabackend.exceptions;

public class UserDontExistsException extends RuntimeException {
    public UserDontExistsException(String message) {
        super(message);
    }
}
