package com.authservice.exception;

public class UsernameExistsException extends AuthException {
    public UsernameExistsException(String username) {

        super("Username already exist: " + username);
    }
}
