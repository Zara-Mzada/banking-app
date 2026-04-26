package com.paymentservice.exception;

import java.util.UUID;

public class TransactionNotFoundException extends PaymentException {
    public TransactionNotFoundException(UUID id) {

        super("Transaction not found with id: " + id);
    }
}
