package com.userservice.exception;

public class GsmExistsException extends UserException {
    public GsmExistsException(String gsmNumber) {

        super("GSM number already exists: " + gsmNumber);
    }
}
